package inputs;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import main.GameScreen;

public class MouseInput implements MouseListener {

    private GameScreen gameScreen; // ← changed from GameEngine

    public MouseInput(GameScreen gameScreen) { // ← changed from GameEngine
        this.gameScreen = gameScreen;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        gameScreen.handleClick(e.getX(), e.getY(), e); // ← one method handles everything
    }

    @Override public void mousePressed(MouseEvent e)  {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e)  {}
    @Override public void mouseExited(MouseEvent e)   {}
}