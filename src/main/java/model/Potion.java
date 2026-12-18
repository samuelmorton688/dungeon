package model;

public class Potion implements Item {

    public static final int HEALING = 1;

    @Override
    public void pickUp(Hero hero) {
        hero.heal(HEALING);
    }

    @Override
    public Look look() {
        return Look.POTION;
    }
}
