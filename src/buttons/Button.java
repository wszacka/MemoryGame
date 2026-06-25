package buttons;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import cards.GameObject;

public class Button extends GameObject {

    private String label;

    private Color bgColor;
    private Color textColor = Color.WHITE;

    public Button(int id, int x, int y, int width, int height, String label) {
        super(id, x, y, width, height);
        this.label   = label;
        this.bgColor = new Color(60, 120, 60);  // default green
    }

    // custom color button
    public Button(int id, int x, int y, int width, int height, String label, Color bgColor) {
        super(id, x, y, width, height);
        this.label   = label;
        this.bgColor = bgColor;
    }
    
    public void setLabel(String label) { //it's for dropdown to work
        this.label = label;
    }
    public void render(Graphics g) {
        // background
        g.setColor(bgColor);
        g.fillRoundRect(x, y, width, height, 15, 15);


        // label — centred inside button
        g.setColor(textColor);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        int textX = x + (width  - g.getFontMetrics().stringWidth(label)) / 2;
        int textY = y + (height + g.getFontMetrics().getAscent()) / 2 - 4;
        g.drawString(label, textX, textY);
    }
}