package towerdefense.rendering;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import towerdefense.Game;
import towerdefense.entities.Bullet;
import towerdefense.entities.Monster;
import towerdefense.entities.Tower;
import towerdefense.entities.Wall;

/**
 * Concrete renderer that translates the current {@link Game} state into Graphics2D calls.
 * Swapping in a different renderer (libGDX, LWJGL, etc.) only requires reimplementing
 * this adapter while the core game logic stays the same.
 */
public class Graphics2DGameRenderer {

    private final BufferedImage towerSprite;

    public Graphics2DGameRenderer() {
        towerSprite = loadSprite("/towerdefense/entities/tower.png");
    }

    public void render(Game game, Graphics2D g) {
        drawGrid(game, g);
        drawWalls(game, g);
        drawTowers(game, g);
        drawMonsters(game, g);
        drawBullets(game, g);
        drawStatus(game, g);
    }

    private void drawGrid(Game game, Graphics2D g) {
        g.setColor(new Color(25, 25, 50));
        for (int i = 0; i <= game.getWidth(); i += game.getGridSize()) {
            g.drawLine(i, 0, i, game.getHeight());
            g.drawLine(0, i, game.getWidth(), i);
        }
    }

    private void drawWalls(Game game, Graphics2D g) {
        // Walls do not have visual state yet, but method kept for future expansion.
        for (@SuppressWarnings("unused") Wall ignored : game.getWalls()) {
            // Intentionally empty.
        }
    }

    private void drawTowers(Game game, Graphics2D g) {
        int size = game.getGridSize()*2;
        g.setColor(Color.CYAN);
        for (Tower tower : game.getTowers()) {
            if (towerSprite != null) {
                g.drawImage(
                    towerSprite,
                    (int) (tower.getX() - size / 2),
                    (int) (tower.getY() - size / 2),
                    size,
                    size,
                    null
                );
            } else {
                g.fillRect(
                    (int) (tower.getX() - size / 2),
                    (int) (tower.getY() - size / 2),
                    size,
                    size
                );
            }
            g.setColor(new Color(0, 255, 255, 40));
            g.drawOval(
                (int) (tower.getX() - tower.getRange()),
                (int) (tower.getY() - tower.getRange()),
                (int) (tower.getRange() * 2),
                (int) (tower.getRange() * 2)
            );
            g.setColor(Color.CYAN);
        }
    }

    private void drawMonsters(Game game, Graphics2D g) {
        int size = game.getGridSize() * 2;
        for (Monster monster : game.getMonsters()) {
            g.setColor(Color.BLUE);
            g.fillRect(
                (int) (monster.getX() - size / 2),
                (int) (monster.getY() - size / 2),
                size,
                size
            );
            // health bar
            g.setColor(Color.RED);
            g.fillRect((int) (monster.getX() - size / 2), (int) (monster.getY() - size / 2 - 5), size, 4);
            g.setColor(Color.GREEN);
            int hpWidth = (int) (size * Math.max(0, monster.getHp()) / Math.max(1.0, monster.getMaxHp()));
            g.fillRect((int) (monster.getX() - size / 2), (int) (monster.getY() - size / 2 - 5), hpWidth, 4);
        }
    }

    private void drawBullets(Game game, Graphics2D g) {
        g.setColor(Color.YELLOW);
        for (Bullet bullet : game.getBullets()) {
            g.fillOval(
                (int) (bullet.getX() - bullet.getRadius()),
                (int) (bullet.getY() - bullet.getRadius()),
                (int) (bullet.getRadius() * 2),
                (int) (bullet.getRadius() * 2)
            );
        }
    }

    private void drawStatus(Game game, Graphics2D g) {
        g.setColor(new Color(25, 140, 140));
        g.fillRect(0, game.getHeight() - 2 * game.getGridSize(), game.getWidth(), 2 * game.getGridSize());

        g.setColor(Color.BLACK);
        g.setFont(new Font("Courier New", Font.PLAIN, 14));
        g.drawString(
            "points: " + game.getPoints() + " | level: " + game.getLevel() + " | attackRate: " + game.getAttackRate(),
            game.getGridSize(),
            game.getHeight() - game.getGridSize()
        );
    }

    private static BufferedImage loadSprite(String resourcePath) {
        try (InputStream stream = Graphics2DGameRenderer.class.getResourceAsStream(resourcePath)) {
            if (stream == null) {
                return null;
            }
            return ImageIO.read(stream);
        } catch (IOException e) {
            return null;
        }
    }
}
