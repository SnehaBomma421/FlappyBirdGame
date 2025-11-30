package flappybird;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;
import java.util.Iterator; 
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener { 

    static final int PANEL_WIDTH = 400;
    static final int PANEL_HEIGHT = 600;
    private static final int GAME_SPEED = 1000 / 60; 
    private final int GROUND_Y = PANEL_HEIGHT - 50; 
    private final int PIPE_SPACING = 200; 

    private Bird bird;
    private Timer timer; 
    private boolean isGameOver = false; 
    private int score = 0;
    private boolean passedPipe = false; 
    
    private ArrayList<Pipe> pipes; 
    private Random random;
    
    // Starry Background variables
    private ArrayList<Point> stars;
    private final int NUM_STARS = 40; 
    
    // --- NEW AESTHETIC COLORS ---
    // Background: Dark Blue Night Sky (from reference image)
    private static final Color NIGHT_SKY_BLUE = new Color(25, 41, 102); 
    // Pipes & Ground: Baby Pink (matches the color used in Pipe.java)
    private static final Color OBSTACLE_PINK = new Color(255, 192, 203); 
    
    GamePanel() {
        this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        this.setBackground(NIGHT_SKY_BLUE); // Set the dark blue background
        
        bird = new Bird(100, 250); 
        pipes = new ArrayList<>();
        random = new Random();
        stars = new ArrayList<>(); // Initialize the stars list
        
        initializeStars(); // Generate the star positions

        timer = new Timer(GAME_SPEED, this); 
        timer.start();
        
        this.addKeyListener(this); 
        this.setFocusable(true);   
        this.requestFocusInWindow();
        
        addPipe();
    }
    
    // Helper method to generate random star coordinates
    private void initializeStars() {
        for (int i = 0; i < NUM_STARS; i++) {
            // Stars are generated above the ground
            int x = random.nextInt(PANEL_WIDTH);
            int y = random.nextInt(GROUND_Y);
            stars.add(new Point(x, y));
        }
    }
    
    private void addPipe() {
        int minGapY = 100;
        int maxGapY = GROUND_Y - 50; 
        int gapCenterY = random.nextInt(maxGapY - minGapY) + minGapY;
        
        pipes.add(new Pipe(PANEL_WIDTH, gapCenterY));
        passedPipe = false; 
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        // 0. Draw the Stars first (below the score, above the ground)
        drawStars(g);
        
        // 1. Draw Pipes
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        
        // 2. Draw the ground (using the Baby Pink color)
        g.setColor(OBSTACLE_PINK); 
        g.fillRect(0, GROUND_Y, PANEL_WIDTH, 50); 
        
        // 3. Draw the bird
        bird.draw(g);

        // 4. Draw Score (using white font for visibility against dark blue)
        g.setColor(Color.WHITE); 
        g.setFont(new Font("Monospaced", Font.BOLD, 24));
        g.drawString("SCORE: " + score, 10, 30);
        
        // 5. Draw Game Over message
        if (isGameOver) {
            g.setColor(OBSTACLE_PINK); 
            g.setFont(new Font("Monospaced", Font.BOLD, 40));
            String msg = "GAME OVER";
            int x = (PANEL_WIDTH - g.getFontMetrics().stringWidth(msg)) / 2;
            g.drawString(msg, x, PANEL_HEIGHT / 2);
            
            g.setFont(new Font("Monospaced", Font.PLAIN, 18));
            String scoreMsg = "Final Score: " + score + " (Press R to Restart)";
            int scoreX = (PANEL_WIDTH - g.getFontMetrics().stringWidth(scoreMsg)) / 2;
            g.drawString(scoreMsg, scoreX, PANEL_HEIGHT / 2 + 50);
        }
    }
    
    // New method to draw the stars (white pixel crosses)
    private void drawStars(Graphics g) {
        g.setColor(Color.WHITE);
        for (Point star : stars) {
            // Draw a simple 5x5 pixel cross (+) for a pixelated star effect
            // We use 5 as the size, and 2 as the offset (5/2 = 2)
            final int STAR_SIZE = 5; 
            final int OFFSET = 2; 

            // Vertical line (5 pixels tall, 1 pixel wide)
            g.fillRect(star.x, star.y - OFFSET, 1, STAR_SIZE); 
            // Horizontal line (5 pixels wide, 1 pixel tall)
            g.fillRect(star.x - OFFSET, star.y, STAR_SIZE, 1);
        }
    }
    
    private int pipeTimer = 0; 

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isGameOver) {
            // A. Update the Bird
            bird.update(); 
            
            // B. Update and manage Pipes
            Iterator<Pipe> iterator = pipes.iterator();
            while (iterator.hasNext()) {
                Pipe pipe = iterator.next();
                pipe.update();
                
                // C. Collision Check
                if (bird.getBounds().intersects(pipe.getTopPipeBounds()) || 
                    bird.getBounds().intersects(pipe.getBottomPipeBounds())) {
                    isGameOver = true;
                }
                
                // D. Scoring Logic
                if (pipe.x + pipe.width < bird.x && !passedPipe) {
                    score++;
                    passedPipe = true;
                }

                // E. Remove off-screen pipes
                if (pipe.x + pipe.width < 0) {
                    iterator.remove();
                }
            }
            
            // F. Pipe Generation Logic
            pipeTimer++;
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < PANEL_WIDTH - PIPE_SPACING) {
                 addPipe();
            }
            
            // G. Ground Collision Check
            if (bird.y + bird.SIZE >= GROUND_Y) {
                bird.y = GROUND_Y - bird.SIZE; 
                bird.velocityY = 0;
                isGameOver = true;
            }
            
        } else {
            // If the game is over, STOP the timer
            timer.stop();
        }
        repaint();
    }
    
    // --- KeyListener Methods (Restart Logic) ---
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE && !isGameOver) {
            bird.flap();
        }
        else if (e.getKeyCode() == KeyEvent.VK_R && isGameOver) {
            // Restart logic
            bird = new Bird(100, 250);
            pipes.clear();
            score = 0;
            isGameOver = false;
            addPipe();
            timer.start();
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}