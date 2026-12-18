package model;

public class Door implements Tile {

    private boolean locked = true;

    @Override
    public boolean letHeroIn(Hero hero) {
        if (locked && hero.useKey()) {
            locked = false;
        }
        return !locked;
    }

    @Override
    public boolean letMonsterIn() {
        return false;
    }

    public boolean isLocked() {
        return locked;
    }

    @Override
    public Look look() {
        return locked ? Look.LOCKED_DOOR : Look.OPEN_DOOR;
    }
}
