package model;

public class Exit implements Tile {

    @Override
    public boolean letHeroIn(Hero hero) {
        return true;
    }

    @Override
    public boolean letMonsterIn() {
        return false;
    }

    @Override
    public void heroArrived(Game game) {
        game.win();
    }

    @Override
    public Look look() {
        return Look.EXIT;
    }
}
