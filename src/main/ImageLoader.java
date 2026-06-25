package main;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class ImageLoader {

    public static BufferedImage[] loadFoodSprites() {
        BufferedImage sheet = loadImage("/food.png");
        int spriteW = 32, spriteH = 32;
        int cols = 5, rows = 5;

        BufferedImage[] sprites = new BufferedImage[cols * rows];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                sprites[row * cols + col] = sheet.getSubimage(
                    col * spriteW,
                    row * spriteH,
                    spriteW,
                    spriteH
                );
            }
        }
        return sprites;
    }

    public static BufferedImage loadHeartImage() {
        return loadImage("/heart.png");
    }

    public static BufferedImage loadBombImage() {
        return loadImage("/bomb.png");
    }

    // reads from classpath
    private static BufferedImage loadImage(String path) {
        try {
            InputStream is = ImageLoader.class.getResourceAsStream(path);
            if (is == null) throw new IOException("Not found: " + path);
            return ImageIO.read(is);
        } catch (IOException e) {
            System.err.println("Failed to load image: " + path);
            return null;
        }
    }
}