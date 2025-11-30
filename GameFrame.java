package flappybird;

import javax.swing.JFrame;

public class GameFrame extends JFrame {

    // Constructor
    GameFrame() {
        // Create a GamePanel (we'll code this next step)
        this.add(new GamePanel());

        // Set window properties
        this.setTitle("Flappy Bird - Java OOP");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack(); // adjusts frame size based on GamePanel size
        this.setVisible(true);
        this.setLocationRelativeTo(null); // centers the window
    }
}
