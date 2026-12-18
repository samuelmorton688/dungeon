package model;

public interface Tile {

    boolean letHeroIn(Hero hero);

    boolean letMonsterIn();

    default void heroArrived(Game game) {
    }

    Look look();
}
