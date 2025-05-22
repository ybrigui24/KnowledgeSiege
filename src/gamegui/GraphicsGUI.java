package gamegui;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GraphicsGUI extends JPanel implements KeyListener {
    private int playerX = 200;  
    private final int playerY = 200;  
    private final int STEP = 10;  
    private Image playerImage;

    public GraphicsGUI() {
        playerImage = new ImageIcon("data/player.gif").getImage(); // replace with your image
        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(playerImage, playerX, playerY, null);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            playerX -= STEP;
        } else if (key == KeyEvent.VK_RIGHT) {
            playerX += STEP;
        }
        repaint(); // redraw the screen to reflect changes
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Player Movement");
        GraphicsGUI gamePanel = new GraphicsGUI();

        frame.add(gamePanel);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
