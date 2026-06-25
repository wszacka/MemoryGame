package cards;

import java.awt.image.BufferedImage;
import main.GameEngine;

public class HeartCard extends SpecialCard {

    public HeartCard(int id, BufferedImage image, int x, int y, int w, int h) {
        super(id, "special_heart", image, x, y, w, h, +3);
    }

    @Override
    public void applyEffect(GameEngine engine) {
        engine.addMoves(effectValue);   // +3
    }

    @Override
    public String getEffectLabel() {
        return "+3 moves! Bonus!";
    }
}