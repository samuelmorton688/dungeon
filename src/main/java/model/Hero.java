package model;

public class Hero {

    public static final int MAX_LIVES = 3;

    private Position position;
    private int lives = MAX_LIVES;
    private int keys = 0;
    private int gold = 0;

    public Hero(Position start) {
        this.position = start;
    }

    void moveTo(Position p) {
        position = p;
    }

    void hurt(int damage) {
        lives = Math.max(0, lives - damage);
    }

    void heal(int amount) {
        lives = Math.min(MAX_LIVES, lives + amount);
    }

    void addKey() {
        keys++;
    }

    boolean useKey() {
        if (keys == 0) {
            return false;
        }
        keys--;
        return true;
    }

    void addGold(int amount) {
        gold += amount;
    }

    public boolean isDead() {
        return lives == 0;
    }

    public Position getPosition() {
        return position;
    }

    public int getLives() {
        return lives;
    }

    public int getKeys() {
        return keys;
    }

    public int getGold() {
        return gold;
    }
}
