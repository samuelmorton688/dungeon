package model;

public class Gold implements Item {

    public static final int VALUE = 10;

    @Override
    public void pickUp(Hero hero) {
        hero.addGold(VALUE);
    }

    @Override
    public Look look() {
        return Look.GOLD;
    }
}
