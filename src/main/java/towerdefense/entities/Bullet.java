package towerdefense.entities;

public class Bullet {

    private double x;
    private double y;
    private final double vx;
    private final double vy;
    private final double radius = 4;

    public Bullet(double x, double y, double vx, double vy) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
    }

    public void update() {
        x += vx;
        y += vy;
    }

    public boolean isOnScreen(int width, int height) {
        return x >= -10 && x <= width + 10 && y >= -10 && y <= height + 10;
    }

    public boolean intersects(Monster monster) {
        double dx = x - monster.getX();
        double dy = y - monster.getY();
        double dist2 = dx * dx + dy * dy;
        double hitRadius = 40;
        return dist2 <= hitRadius * hitRadius;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getRadius() {
        return radius;
    }
}
