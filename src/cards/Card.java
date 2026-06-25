package cards;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Card extends GameObject {

    private String symbol;         // kept for matching logic (e.g. "food_3")
    private BufferedImage image;   // the actual picture drawn on the front
    private boolean isFaceUp;
    private boolean isMatched;

    private static final Color BACK_COLOR    = new Color(70, 90, 140);
    private static final Color FRONT_COLOR   = new Color(240, 235, 220);
    private static final Color MATCHED_COLOR = new Color(100, 190, 120);

    public Card(int id, String symbol, BufferedImage image, int x, int y, int width, int height) {
    	super(id,x,y,width,height);
    	this.symbol  = symbol;
    	this.image   = image;
    	this.isFaceUp  = false;
    	this.isMatched = false;
    }
    
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void flip() {
        if (!isMatched) isFaceUp = !isFaceUp;
    }

    public boolean isMatch(Card other) {
        return this.symbol.equals(other.symbol);
    }

    public void setMatched(boolean matched) {
        this.isMatched = matched;
        this.isFaceUp  = true;
    }

    @Override
    public void render(Graphics g) {
        // background fill
        if (isMatched) {
            g.setColor(MATCHED_COLOR);
        } else if (isFaceUp) {
            g.setColor(FRONT_COLOR);
        } else {
            g.setColor(BACK_COLOR);
        }
        g.fillRoundRect(x, y, width, height, 20, 20);

        // draw image centred on card front
        if (isFaceUp && image != null) {
            int padding = 12;
            int imgSize = Math.min(width, height) - padding * 2;
            int imgX = x + (width  - imgSize) / 2;
            int imgY = y + (height - imgSize) / 2;
            g.drawImage(image, imgX, imgY, imgSize, imgSize, null);
        }
    }

    // getters
    public String getSymbol()  { return symbol; }
    public boolean isFaceUp()  { return isFaceUp; }
    public boolean isMatched() { return isMatched; }
}