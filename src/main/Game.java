package main;


import javax.swing.JFrame;



public class Game extends JFrame implements Runnable {

	private static final long serialVersionUID = 1L; //it told me to add it
	private final GameScreen gameScreen;
    private Thread gameThread;
    

    private final double FPS_SET = 120.0;
    private final double UPS_SET = 60.0;

    public Game() {
    	setTitle("Memory Game");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        gameScreen = new GameScreen();
        add(gameScreen);
        pack(); //we put it after we add everything
        setVisible(true);
    }
   

    private void start() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public static void main(String[] args) {
        Game game = new Game();
        game.start();
    }

    @Override
    public void run() {
        double timePerFrame = 1000000000 / FPS_SET; //bilion nanoseconds => 1sec
        double timePerUpdate = 1000000000 / UPS_SET;
        long lastTimeCheck = System.currentTimeMillis();
        long lastFrame = System.nanoTime();
        long lastUpdate = System.nanoTime();

        int frames = 0;
        int updates = 0;

        long now;

        while (true) {
            //render
            now = System.nanoTime();
            if (now - lastFrame >= timePerFrame) {
                lastFrame = now;
                repaint();
                frames++;
            }
            //update
            if (now - lastUpdate >= timePerUpdate) {
                lastUpdate = now;
                gameScreen.update();
                updates++;
            }
            //checking fps and ups
            if (System.currentTimeMillis() - lastTimeCheck >= 1000) {
                System.out.println("FPS: " + frames + " | UPS: " + updates);
                frames = 0;
                updates = 0;
                lastTimeCheck = System.currentTimeMillis();
            }
        }

    }
}

