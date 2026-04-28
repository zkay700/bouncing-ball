// Task 1: Bouncing Ball Animation
// Create an animated ball that bounces around the screen inside a JPanel.
// Use a Timer for smooth animation. The ball should change direction when it hits the edge of the JPanel.
// Implement a KeyListener to change the ball's direction when the arrow keys are pressed.

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BouncingBall extends JPanel {

    private int ballX = 50, ballY = 50, ballSpeedX = 2, ballSpeedY = 2;

    public BouncingBall() {
        // Set up the JPanel size, background, and timer for animation
        // Add KeyListener to move the ball based on arrow keys
        // Start the Timer to update the ball's position periodically

        JFrame frame = new JFrame();
        this.setPreferredSize(new Dimension(400,640));
        this.setBackground(Color.BLACK);

        frame.add(this);
        frame.pack();
        frame.setVisible(true);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        addKeyListener(new BallKeyListener());
        setFocusable(true);

        requestFocusInWindow();

        new Thread(() -> updateBallPosition()).start();


        
    }

    @Override
    public void paintComponent(Graphics g) {
        // Override paintComponent to draw the ball and update its position
        // Draw the ball at its current position (ballX, ballY)
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        g2d.setColor(Color.RED);

        g2d.fillOval(ballX, ballY, 40, 40);
    }

    private void updateBallPosition() {
        // Update the ball's position and reverse its direction if it hits the edge of the panel
        // Call repaint to animate the ball's movement

        try {

            while (true) {
                ballX += ballSpeedX;
                ballY += ballSpeedY;

                if (ballX <= 0 || ballX >= getWidth() - 40) {
                    ballSpeedX *= -1;
                }

                else if (ballY <= 0 || ballY >= getHeight() - 40) {
                    ballSpeedY *= - 1;
                }

                repaint();
                Thread.sleep(7);
            }

        }

        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public class BallKeyListener implements KeyListener {
        public void keyPressed(KeyEvent e) {
            // Change ball direction based on arrow key presses
            
            if (e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT) {
                ballSpeedX *= -1;
            }

            if (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_DOWN) {
                ballSpeedY *= -1;
            }
        }

        public void keyReleased(KeyEvent e) {}
        public void keyTyped(KeyEvent e) {}
    }

    public static void main(String[] args) {
        // Create JFrame, add BouncingBall panel, and start animation
        new BouncingBall();
        
        

    }
}
