package model;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public class Ghost extends Monster {

    public static final int HEALTH = 2;

    public Ghost(Position start) {
        super(start, HEALTH);
    }

    @Override
    protected Optional<Position> chooseCell(List<Position> possible, Position hero, Random random) {
        Position best = null;
        int bestDistance = getPosition().distanceTo(hero);
        // strict < so if equal we keep the first one (up, right, down, left)
        for (Position p : possible) {
            int d = p.distanceTo(hero);
            if (d < bestDistance) {
                best = p;
                bestDistance = d;
            }
        }
        return Optional.ofNullable(best);
    }

    @Override
    public Look look() {
        return Look.GHOST;
    }
}
