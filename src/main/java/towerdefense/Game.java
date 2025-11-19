package towerdefense;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import towerdefense.entities.Bullet;
import towerdefense.entities.Monster;
import towerdefense.entities.Tower;
import towerdefense.entities.Wall;

/**
 * Game state container that manages entity updates and rendering.
 */
public class Game {

    private final int width;
    private final int height;
    private final int gridSize;

    private final List<Monster> monsters = new ArrayList<>();
    private final List<Tower> towers = new ArrayList<>();
    private final List<Bullet> bullets = new ArrayList<>();
    private final List<Wall> walls = new ArrayList<>();

    int points = 15;
    int level = 1;
    int attackRate = 15;
    int frameCount = 0;

    public Game(int width, int height, int gridSize) {
        this.width = width;
        this.height = height;
        this.gridSize = gridSize;
    }

    public void update() {
        frameCount++;
        spawnMonsterIfNeeded();
        updateMonsters();
        updateTowers();
        updateBullets();
        testCollisions();
    }

    public void placeTower(int mouseX, int mouseY) {
        if (points < 10) {
            return;
        }
        int gx = snapToGrid(mouseX);
        int gy = snapToGrid(mouseY);
        towers.add(new Tower(this, gx, gy));
        points -= 10;
    }

    private void spawnMonsterIfNeeded() {
        int interval = Math.max(15, 175 - level * 2);
        if (frameCount % interval != 0) {
            return;
        }

        int x = snapToGrid((int) (Math.random() * (width - gridSize * 2)) + gridSize);
        int y = -gridSize;

        double speed = 1 + Math.random();
        int hp = Math.max(1, level + (int) (Math.random() * 3));

        monsters.add(new Monster(x, y, hp, speed));
        level++;
    }

    private void updateMonsters() {
        Iterator<Monster> iterator = monsters.iterator();
        while (iterator.hasNext()) {
            Monster monster = iterator.next();
            monster.update();
            if (monster.getY() > height + 40) {
                points--;
                iterator.remove();
            }
        }
    }

    private void updateTowers() {
        for (Tower tower : towers) {
            tower.update();
        }
    }

    private void updateBullets() {
        Iterator<Bullet> iterator = bullets.iterator();
        while (iterator.hasNext()) {
            Bullet bullet = iterator.next();
            bullet.update();
            if (!bullet.isOnScreen(width, height)) {
                iterator.remove();
            }
        }
    }

    private void testCollisions() {
        Iterator<Bullet> bit = bullets.iterator();
        while (bit.hasNext()) {
            Bullet bullet = bit.next();
            Monster hitMonster = null;
            for (Monster monster : monsters) {
                if (bullet.intersects(monster)) {
                    hitMonster = monster;
                    break;
                }
            }
            if (hitMonster != null) {
                if (hitMonster.applyDamage(2)) {
                    monsters.remove(hitMonster);
                    points += 1;
                }
                bit.remove();
            }
        }
    }

    private int snapToGrid(int value) {
        return value - (value % gridSize) + gridSize / 2;
    }

    public List<Monster> getMonsters() {
        return Collections.unmodifiableList(monsters);
    }

    public List<Tower> getTowers() {
        return Collections.unmodifiableList(towers);
    }

    public List<Bullet> getBullets() {
        return Collections.unmodifiableList(bullets);
    }

    public List<Wall> getWalls() {
        return Collections.unmodifiableList(walls);
    }

    public int getFrameCount() {
        return frameCount;
    }

    public int getAttackRate() {
        return attackRate;
    }

    public int getGridSize() {
        return gridSize;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getPoints() {
        return points;
    }

    public int getLevel() {
        return level;
    }

    public void addBullet(Bullet bullet) {
        bullets.add(bullet);
    }
}
