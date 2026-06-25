package buttons;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class Dropdown extends Button {

    private String[] options;
    private int selectedIndex = 0;
    private boolean isOpen    = false;

    private Button[] optionButtons;

    private static final int OPTION_HEIGHT = 40;

    private Color arrowColor = new Color(255, 215, 0);

    public Dropdown(int id, int x, int y, int width, String[] options) {
        super(id, x, y, width, OPTION_HEIGHT, options[0] , new Color(40, 55, 90));
        this.options = options;

        optionButtons = new Button[options.length];
        for (int i = 0; i < options.length; i++) {
            int optY = y + OPTION_HEIGHT + (i * OPTION_HEIGHT);
            optionButtons[i] = new Button(id + i + 1, x, optY, width, OPTION_HEIGHT, options[i], new Color(60, 75, 110));
        }
    }

    @Override
    public void render(Graphics g) {
        super.render(g); // ← draws the main box like a normal Button

        // just add the arrow on top
        g.setColor(arrowColor);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(isOpen ? "▲" : "▼", x + width - 30, y + 26);

        // draw option buttons below when open
        if (isOpen) {
            for (Button btn : optionButtons) {
                btn.render(g);
            }
        }
    }

    public void onClick(int mx, int my) {
        if (contains(mx, my)) {
            isOpen = !isOpen;
            return;
        }

        if (isOpen) {
            for (int i = 0; i < optionButtons.length; i++) {
                if (optionButtons[i].contains(mx, my)) {
                    selectedIndex = i;
                    setLabel(options[i]);
                    isOpen = false;
                    return;
                }
            }
            isOpen = false;
        }
    }

    public int getSelectedIndex() { return selectedIndex; }
    public boolean isOpen()       { return isOpen; }
}