package cards;

import java.awt.Graphics;

public abstract class GameObject {

    protected int id;
    protected int x, y, width, height;

    public GameObject(int id,int x, int y, int width, int height) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public abstract void render(Graphics g);

    public boolean contains(int mx, int my) {
        if (mx < this.x) return false;
        if (mx > this.x + this.width) return false;
        if (my < this.y) return false;
        if (my > this.y + this.height) return false;
        return true;
    }

    public int getId() { return id; }
    public int getX()          { return x; }
    public int getY()          { return y; }
}