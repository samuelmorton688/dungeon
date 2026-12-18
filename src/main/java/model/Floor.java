package model;

public class Floor implements Tile {

    @Override
    public boolean letHeroIn(Hero hero) {
        return true;
    }

    @Override
    public boolean letMonsterIn() {
        return true;
    }

    @Override
    public Look look() {
        return Look.FLOOR;
    }
}
