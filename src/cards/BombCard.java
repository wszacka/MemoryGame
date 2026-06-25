package cards;

import java.awt.image.BufferedImage;
import main.GameEngine;

public class BombCard extends SpecialCard {

    public BombCard(int id, BufferedImage image, int x, int y, int w, int h) {
        super(id, "special_bomb", image, x, y, w, h, -3);
    }

    @Override
    public void applyEffect(GameEngine engine) {
        engine.addMoves(effectValue);   // -3
    }

    @Override
    public String getEffectLabel() {
        return "-3 moves! Boom!";
    }
}