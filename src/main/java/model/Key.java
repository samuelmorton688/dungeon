package model;

public class Key implements Item {

    @Override
    public void pickUp(Hero hero) {
        hero.addKey();
    }

    @Override
    public Look look() {
        return Look.KEY;
    }
}
