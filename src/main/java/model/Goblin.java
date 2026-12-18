package model;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public class Goblin extends Monster {

    public static final int HEALTH = 1;

    public Goblin(Position start) {
        super(start, HEALTH);
    }

    @Override
    protected Optional<Position> chooseCell(List<Position> possible, Position hero, Random random) {
        return Optional.of(possible.get(random.nextInt(possible.size())));
    }

    @Override
    public Look look() {
        return Look.GOBLIN;
    }
}
