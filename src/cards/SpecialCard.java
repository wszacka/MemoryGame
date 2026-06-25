package cards;

import java.awt.image.BufferedImage;
import main.GameEngine;

public abstract class SpecialCard extends Card {

    protected int effectValue;

    public SpecialCard(int id, String symbol, BufferedImage image,
                       int x, int y, int w, int h, int effectValue) {
        super(id, symbol, image, x, y, w, h);
        this.effectValue = effectValue;
    }

    public abstract void applyEffect(GameEngine engine);
    public abstract String getEffectLabel();
    public int getEffectValue() { return effectValue; }
}
