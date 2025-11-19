package towerdefense;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import towerdefense.rendering.Graphics2DGameRenderer;

/**
 * Handles the active game loop and forwards input to the Game instance.
 */
public class GamePanel extends JPanel implements Runnable, MouseListener, KeyListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 800;
    private static final int GRID_SIZE = 40;

    private Thread gameThread;
    private boolean running;

    private final Game game;
    private final Graphics2DGameRenderer renderer = new Graphics2DGameRenderer();

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        requestFocusInWindow();

        addMouseListener(this);
        addKeyListener(this);

        game = new Game(WIDTH, HEIGHT, GRID_SIZE);
    }

    public void startGameLoop() {
        if (gameThread == null || !running) {
            running = true;
            gameThread = new Thread(this, "game-loop");
            gameThread.start();
        }
    }

    @Override
    public void run() {
        final double fps = 60.0;
        final double timePerFrame = 1_000_000_000.0 / fps;

        long lastTime = System.nanoTime();
        double delta = 0;

        while (running) {
            long now = System.nanoTime();
            delta += (now - lastTime) / timePerFrame;
            lastTime = now;

            while (delta >= 1) {
                game.update();
                delta--;
            }

            repaint();

            try {
                Thread.sleep(2);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics rawGraphics) {
        super.paintComponent(rawGraphics);
        renderer.render(game, (Graphics2D) rawGraphics);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (SwingUtilities.isLeftMouseButton(e)) {
            game.placeTower(e.getX(), e.getY());
        }
    }

    @Override public void mousePressed(MouseEvent e) { }
    @Override public void mouseReleased(MouseEvent e) { }
    @Override public void mouseEntered(MouseEvent e) { }
    @Override public void mouseExited(MouseEvent e) { }

    @Override public void keyTyped(KeyEvent e) { }
    @Override public void keyPressed(KeyEvent e) { }
    @Override public void keyReleased(KeyEvent e) { }
}
