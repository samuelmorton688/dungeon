package model;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public abstract class Monster {

    public static final int DAMAGE = 1;

    private Position position;
    private int health;

    protected Monster(Position start, int health) {
        this.position = start;
        this.health = health;
    }

    void act(Dungeon dungeon, Hero hero, Random random) {
        List<Position> possible = dungeon.cellsAMonsterCanReach(position);
        if (possible.isEmpty()) {
            return;
        }
        Optional<Position> choice = chooseCell(possible, hero.getPosition(), random);
        choice.ifPresent(cell -> {
            if (cell.equals(hero.getPosition())) {
                hero.hurt(DAMAGE);
            } else {
                position = cell;
            }
        });
    }

    protected abstract Optional<Position> chooseCell(List<Position> possible, Position hero, Random random);

    public abstract Look look();

    void takeHit(int damage) {
        health = Math.max(0, health - damage);
    }

    public boolean isDead() {
        return health == 0;
    }

    public Position getPosition() {
        return position;
    }

    public int getHealth() {
        return health;
    }
}
