package flappybird;

import java.awt.*;
import javax.swing.ImageIcon;
import java.awt.Rectangle;

public class Bird {

    public int x;
    public int y;
    public final int SIZE = 45; 
    
    // The image must be accessible globally within the class
    private Image birdImage; 

    public double velocityY = 0; 
    private final double GRAVITY = 0.4; 
    private final double JUMP_VELOCITY = -7 ; 
    
    public Bird(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        
        // --- IMAGE LOADING LOGIC ---
        try {
            // *** FIX APPLIED HERE: Assumes your file is named pixel_bird.png ***
        	ImageIcon icon = new ImageIcon(getClass().getResource("/pixel_bird.png"));
            // Scale the image to fit the SIZE (30x30)
            this.birdImage = icon.getImage().getScaledInstance(SIZE, SIZE, Image.SCALE_SMOOTH);
        } catch (Exception e) {
            // Prints the error (which you saw) and falls back to a circle.
            System.err.println("Error loading bird image! Drawing pink circle instead. Error: " + e.getMessage());
            this.birdImage = null; 
        }
    }

    public void update() {
        velocityY += GRAVITY; 
        y += velocityY; 
        
        if (y < 0) {
            y = 0;
            velocityY = 0;
        }
    }
    
    public void flap() {
        velocityY = JUMP_VELOCITY; 
    }

    public void draw(Graphics g) {
        // --- UPDATED DRAWING LOGIC ---
        if (birdImage != null) {
            g.drawImage(birdImage, x, y, null);
        } else {
            // Fallback: Draw a simple pink circle
            g.setColor(Color.PINK);
            g.fillOval(x, y, SIZE, SIZE);
        }
    }
    
    public Rectangle getBounds() {
        return new Rectangle(x, y, SIZE, SIZE);
    }
}