package main;

import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import buttons.Button;
import cards.*;

public class GameEngine {

    private Board board;

    private Card firstFlipped  = null;
    private Card secondFlipped = null;

    // small delay after two cards are shown before flipping them back
    private boolean waitingToFlipBack = false;
    private long    flipBackTimer     = 0;
    private static final long FLIP_BACK_DELAY = 1000; // 1 second in ms

    // feedback message shown after a special card match
    private String effectMessage = "";
    private long   effectMsgTimer = 0;
    private static final long MSG_DURATION = 2000; // 2 seconds

    private int moveCount = 0;
    private int movesLeft;
    private int startingMoves; // how many moves player gets
    private int boardCols, boardRows;
    
    
    private boolean gameWon  = false;
    private boolean gameOver = false; 
    
    private Button restartButton = new Button(99, 50, 540, 200, 50, "Play Again");

    public GameEngine(int cols, int rows, int startingMoves) {
        // Load images once here
        BufferedImage[] foodSprites = ImageLoader.loadFoodSprites();
        BufferedImage   heartImg    = ImageLoader.loadHeartImage();
        BufferedImage   bombImg     = ImageLoader.loadBombImage();
        boardCols = cols;
        boardRows = rows;
        this.startingMoves = startingMoves;
        movesLeft = startingMoves;

        board = new Board(boardCols, boardRows);
        board.buildBoard(foodSprites, heartImg, bombImg);
    }

    // Called by GameScreen on every mouse click
    public void onCardClick(MouseEvent e) { //used in MouseInput.java when we click a mouse
        if (gameWon || gameOver || waitingToFlipBack) return;
        if (movesLeft <= 0 && !board.allMatched()) {
            gameOver = true;     
            return;
        }

        Card clicked = board.getCardAt(e.getX(), e.getY());

        if (clicked == null)         return;
        if (clicked.isFaceUp())      return;
        if (clicked.isMatched())     return;

        clicked.flip();

        // check if clicked card is special => get an effect immediately
        if (clicked instanceof SpecialCard) {
            SpecialCard sc = (SpecialCard) clicked;
            sc.applyEffect(this);
            showEffectMessage(sc.getEffectLabel());
            clicked.setMatched(true);
        }

        if (firstFlipped == null) {
            // first card clicked
            firstFlipped = clicked;

        } else {
            // second card clicked
            secondFlipped = clicked;
            moveCount++;
            movesLeft--;

            if (firstFlipped.isMatch(secondFlipped)) {
                // when its a match
                firstFlipped.setMatched(true);
                secondFlipped.setMatched(true);
                firstFlipped  = null;
                secondFlipped = null;

                if (board.allMatched()) gameWon = true;

            } else {
                // no match => flip them back
                waitingToFlipBack = true; //if statement in update
                flipBackTimer     = System.currentTimeMillis();
            }
        }
    }

    // Called by the game loop every frame — handles the flip-back timer
    public void update() {
        if (waitingToFlipBack) {
            long now = System.currentTimeMillis();
            if (now - flipBackTimer >= FLIP_BACK_DELAY) {
                firstFlipped.flip();
                secondFlipped.flip();
                firstFlipped      = null;
                secondFlipped     = null;
                waitingToFlipBack = false;
            }
        }

        // clear effect message after its timer expires
        if (!effectMessage.isEmpty()) {
            if (System.currentTimeMillis() - effectMsgTimer >= MSG_DURATION) {
                effectMessage = "";
            }
        }
    }
    
    public void onRestartClick(MouseEvent e) {
        if (restartButton.contains(e.getX(), e.getY())) {
            restart();
        }
    }
    
    public void restart() {
        moveCount         = 0;
        movesLeft         = this.startingMoves;
        gameWon           = false;
        gameOver          = false;
        firstFlipped      = null;
        secondFlipped     = null;
        waitingToFlipBack = false;
        effectMessage     = "";

        BufferedImage[] foodSprites = ImageLoader.loadFoodSprites();
        BufferedImage   heartImg    = ImageLoader.loadHeartImage();
        BufferedImage   bombImg     = ImageLoader.loadBombImage();
        board = new Board(boardCols, boardRows);
        board.buildBoard(foodSprites, heartImg, bombImg);
    }

    // Called by HeartCard and BombCard via applyEffect()
    public void addMoves(int amount) {
    	movesLeft += amount; 
        if (movesLeft < 0) movesLeft = 0;  // floor at zero — can't go negative
    }

    private void showEffectMessage(String msg) {
        effectMessage = msg;
        effectMsgTimer = System.currentTimeMillis();
    }

    public boolean isGameWon() { return gameWon; }
    public int getMoveCount()  { return moveCount; }
    public int getMovesLeft()        { return movesLeft; }
    public String getEffectMessage() { return effectMessage; }
    public boolean isGameOver()      { return gameOver; }
    public Board getBoard()           { return board; }
    public Button getRestartButton()  { return restartButton; }
}