package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

import buttons.Dropdown;
import inputs.MouseInput;


public class GameScreen extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final int WIDTH  = 1200;
    private static final int HEIGHT = 700;
    private static final int PANEL_WIDTH = 300; // left UI panel width
    
    private static final int STARTING_MOVES_EASY = 25;
    private static final int STARTING_MOVES_HARD = 40;
    

    private GameEngine gameEngine;
    private Dropdown difficultyDropdown;

    public GameScreen() {
        setPanelSize();
        setBackground(new Color(30, 40, 60));
        gameEngine = new GameEngine(4,4,STARTING_MOVES_EASY);
        String[] options = { "Easy - 4x4", "Hard - 6x6" };
        difficultyDropdown = new Dropdown(1, 30, 360, 240, options);
        addMouseListener(new MouseInput(this));
    }

    private void setPanelSize() {
        Dimension size = new Dimension(WIDTH, HEIGHT);
        setMinimumSize(size);
        setPreferredSize(size);
        setMaximumSize(size);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderPanel(g);
        gameEngine.getBoard().render(g);
        gameEngine.getRestartButton().render(g);
    }

    private void renderPanel(Graphics g) {
        // panel background
        g.setColor(new Color(20, 28, 48));
        g.fillRect(0, 0, PANEL_WIDTH, HEIGHT);

        // right border of panel
        g.setColor(new Color(60, 80, 120));
        g.drawLine(PANEL_WIDTH - 1, 0, PANEL_WIDTH - 1, HEIGHT);

        // title
        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.setColor(new Color(255, 215, 0));
        g.drawString("Memory Game", 30, 60);

        // divider
        g.setColor(new Color(60, 80, 120));
        g.drawLine(20, 80, 280, 80);

        // moves left
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.setColor(Color.WHITE);
        g.drawString("Moves Left:", 30, 120);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.setColor(new Color(100, 220, 100));
        g.drawString(String.valueOf(gameEngine.getMovesLeft()), 30, 180);

        // divider
        g.setColor(new Color(60, 80, 120));
        g.drawLine(20, 200, 280, 200);
        
        // difficulty dropdown
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.setColor(Color.WHITE);
        g.drawString("Difficulty:", 30, 330);
        difficultyDropdown.render(g);

        // moves used
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.setColor(Color.WHITE);
        g.drawString("Moves Used:", 30, 235);
        g.setFont(new Font("Arial", Font.BOLD, 36));
        g.setColor(new Color(180, 180, 255));
        g.drawString(String.valueOf(gameEngine.getMoveCount()), 30, 275);

        // divider
        g.setColor(new Color(60, 80, 120));
        g.drawLine(20, 295, 280, 295);

        // effect message
        if (!gameEngine.getEffectMessage().isEmpty()) {
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.setColor(new Color(255, 100, 100));
            g.drawString(gameEngine.getEffectMessage(), 30, 440);
        }

        // legend
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.setColor(new Color(150, 150, 150));
        g.drawString("Heart = +3 moves", 30, 630);
        g.drawString("Bomb  = -3 moves", 30, 660);

        // win / game over
        if (gameEngine.isGameWon()) {
            g.setFont(new Font("Arial", Font.BOLD, 26));
            g.setColor(new Color(255, 215, 0));
            g.drawString("You Win!", 80, 440);
        }

        if (gameEngine.isGameOver()) {
            g.setFont(new Font("Arial", Font.BOLD, 26));
            g.setColor(new Color(220, 50, 50));
            g.drawString("Game Over!", 70, 440);
        }
    }
    
    public void handleClick(int mx, int my, MouseEvent e) {
    	boolean wasOpen = difficultyDropdown.isOpen();
        difficultyDropdown.onClick(mx, my);
        boolean isNowClosed = !difficultyDropdown.isOpen();

        // option was selected — rebuild the game with new difficulty
        if (wasOpen && isNowClosed) {
            switch (difficultyDropdown.getSelectedIndex()) {
                case 0: gameEngine = new GameEngine(4, 4, STARTING_MOVES_EASY); break;  // easy
                case 1: gameEngine = new GameEngine(6, 6, STARTING_MOVES_HARD); break;  // hard
            }
        }
        gameEngine.onRestartClick(e);
        gameEngine.onCardClick(e);
    }

    public void update() {
        gameEngine.update();
    }
}