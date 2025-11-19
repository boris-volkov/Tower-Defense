package towerdefense.entities;

public class Monster {

    private final int maxHp;

    private double x;
    private double y;
    private int hp;
    private double speed;

    public Monster(double x, double y, int hp, double speed) {
        this.x = x;
        this.y = y;
        this.hp = hp;
        this.maxHp = hp;
        this.speed = speed;
    }

    public void update() {
        y += speed;
    }

    public boolean applyDamage(int amount) {
        hp -= amount;
        return hp <= 0;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public double getSpeed() {
        return speed;
    }
}
