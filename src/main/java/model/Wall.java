package model;

public class Wall implements Tile {

    @Override
    public boolean letHeroIn(Hero hero) {
        return false;
    }

    @Override
    public boolean letMonsterIn() {
        return false;
    }

    @Override
    public Look look() {
        return Look.WALL;
    }
}
