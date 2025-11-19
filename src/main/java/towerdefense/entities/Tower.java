package towerdefense.entities;

import towerdefense.Game;

public class Tower {

    private final Game game;
    private final double range = 620;
    private Monster target;

    private final double x;
    private final double y;

    public Tower(Game game, double x, double y) {
        this.game = game;
        this.x = x;
        this.y = y;
    }

    public void update() {
        acquireTarget();
        shootIfReady();
    }

    private void acquireTarget() {
        if (game.getMonsters().isEmpty()) {
            target = null;
            return;
        }
        Monster best = null;
        double bestDist = Double.MAX_VALUE;
        for (Monster monster : game.getMonsters()) {
            double dist = distance(x, y, monster.getX(), monster.getY());
            if (dist < range && dist < bestDist) {
                bestDist = dist;
                best = monster;
            }
        }
        target = best;
    }

    private void shootIfReady() {
        if (target == null) {
            return;
        }
        if (game.getFrameCount() % game.getAttackRate() != 0) {
            return;
        }

        double dx = target.getX() - x;
        double dy = target.getY() - y;
        double mag = Math.sqrt(dx * dx + dy * dy);
        if (mag == 0) {
            return;
        }

        double vx = dx / mag * 15;
        double vy = dy / mag * 15;

        game.addBullet(new Bullet(x, y, vx, vy));
    }

    private static double distance(double ax, double ay, double bx, double by) {
        double dx = ax - bx;
        double dy = ay - by;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getRange() {
        return range;
    }
}
