package flappybird;

import java.awt.*;
import java.awt.Rectangle;

public class Pipe {

    public int x;
    public int width = 60;
    public int gapHeight = 170; 
    public int gapY; 
    public int speedX = -4; 
    
    // Custom Color for the Pipes: Updated to the vibrant magenta pink (255, 60, 160)
    public Color color = new Color(255, 60, 160); 
    
    // Constructor: Takes the starting X position and the vertical position of the gap
    public Pipe(int startX, int gapCenterY) {
        this.x = startX;
        this.gapY = gapCenterY;
    }
    
    // Behavior: Moves the pipe horizontally
    public void update() {
        x += speedX; // Move left
    }

    // Behavior: Draws the two parts of the pipe (top and bottom)
    public void draw(Graphics g) {
        g.setColor(this.color);
        
        // 1. Calculate the Y-position for the top pipe
        int topPipeHeight = gapY - (gapHeight / 2);
        g.fillRect(x, 0, width, topPipeHeight);

        // 2. Calculate the Y-position for the bottom pipe
        int bottomPipeY = gapY + (gapHeight / 2);
        g.fillRect(x, bottomPipeY, width, GamePanel.PANEL_HEIGHT - bottomPipeY);
    }
    
    // Behavior: Returns the rectangular bounds for the top pipe section
    public Rectangle getTopPipeBounds() {
        int topPipeHeight = gapY - (gapHeight / 2);
        return new Rectangle(x, 0, width, topPipeHeight);
    }
    
    // Behavior: Returns the rectangular bounds for the bottom pipe section
    public Rectangle getBottomPipeBounds() {
        int bottomPipeY = gapY + (gapHeight / 2);
        return new Rectangle(x, bottomPipeY, width, GamePanel.PANEL_HEIGHT - bottomPipeY);
    }
}