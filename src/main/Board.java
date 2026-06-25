package main;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;

import cards.*;

public class Board {

    private ArrayList<Card> cards;   // Collections — ticks that rubric box

    private int cols;
    private int rows;
    private int numberOfPairs;
    private int numberOfSpecials;

    // card dimensions and spacing
    private int cardW;
    private int cardH;
    private static final int GAP      = 20;
    private static final int OFFSET_X = 520;   // left margin
    private static final int OFFSET_Y = 80;   // top margin

    public Board(int cols, int rows) {
        this.cols  = cols;
        this.rows  = rows;
        this.cards = new ArrayList<>();
        calculateCardSize();
        getNumberOfPairs();
    }

    // Called once by GameEngine to build the deck
    // foodSprites: the 25 sliced sprites from ImageLoader
    // heartImg / bombImg: the special card images
    public void buildBoard(BufferedImage[] foodSprites,
                           BufferedImage heartImg,
                           BufferedImage bombImg) {
        cards.clear(); //lets clean an array before adding new sprites
        ArrayList<Card> deck = new ArrayList<>();
        
        // create a list of all 30 sprite indices and shuffle them
        ArrayList<Integer> spriteIndices = new ArrayList<>();
        for (int i = 0; i < 25; i++) {
            spriteIndices.add(i);
        }
        // shuffle using Collections
        Collections.shuffle(spriteIndices);
        int id = 0;
        for (int i = 0; i < numberOfPairs; i++) {
        	int randomIndex = spriteIndices.get(i);
            String symbol = "food_" + randomIndex;
            // add the card TWICE to make a pair — x=0,y=0 as placeholder
            // positions are calculated below after shuffle
            deck.add(new Card(id++, symbol, foodSprites[randomIndex], 0, 0, cardW, cardH));
            deck.add(new Card(id++, symbol, foodSprites[randomIndex], 0, 0, cardW, cardH));
        }

        //add one heart pair and one bomb pair
        for (int i = 0; i < numberOfSpecials; i++) {
        	deck.add(new HeartCard(id++, heartImg, 0, 0, cardW, cardH));
            deck.add(new BombCard(id++, bombImg,   0, 0, cardW, cardH));
        }

        // shuffle using Collections
        Collections.shuffle(deck);

        // ── Step 4: assign screen positions after shuffle ──
        for (int i = 0; i < deck.size(); i++) {
            int col = i % cols;
            int row = i / cols;
            int x   = OFFSET_X + col * (cardW + GAP);
            int y   = OFFSET_Y + row * (cardH + GAP);
            deck.get(i).setPosition(x, y);
        }

        cards.addAll(deck);
    }
    
    // calculates card size to fit the grid inside the available space
    private void calculateCardSize() {
    	if (rows == 4) {
    		cardW = 120;
    		cardH = 120;
    	} else if (rows == 6) {
    		cardW = 75;
    		cardH = 75;
    	}
    }

    // Render every card on screen
    public void render(Graphics g) {
        for (Card card : cards) {
            card.render(g);
        }
    }

    // Returns the card the player clicked, or null if none
    public Card getCardAt(int mx, int my) {
        for (Card card : cards) {
            if (card.contains(mx, my)) return card;
        }
        return null;
    }

    // Check if all cards are matched => used by GameEngine to detect win
    public boolean allMatched() {
        for (Card card : cards) {
        	if (card instanceof SpecialCard) continue; // skip hearts and bombs
            if (!card.isMatched()) return false;
        }
        return true;
    }
    
    private void getNumberOfPairs() {
    	if ( rows == 4) {
    		this.numberOfPairs = (this.rows * this.cols - 2)/2;
    		this.numberOfSpecials = 1;
    	} else if (rows == 6) {
    		this.numberOfPairs = (this.rows * this.cols - 4)/2;
    		this.numberOfSpecials = 2;
    	}
    	
    }
    
    //getters
    public Card getCard(int index) { return cards.get(index); }
    public ArrayList<Card> getCards() { return cards; }
    public int getTotalCards() { return cards.size(); }
}