package model;

import java.util.Random;

public class Game {

    public static final int HERO_DAMAGE = 1;

    private final String levelText;
    private final Random random;

    private Dungeon dungeon;
    private Hero hero;
    private GameState state;
    private int turn;
    private int defeated;

    public Game(String levelText, Random random) {
        this.levelText = levelText;
        this.random = random;
        restart();
    }

    public static Game standard() {
        return new Game(Levels.FIRST, new Random());
    }

    public void restart() {
        LevelParser parser = new LevelParser(levelText);
        dungeon = parser.dungeon();
        hero = parser.hero();
        state = GameState.PLAYING;
        turn = 0;
        defeated = 0;
    }

    public void moveHero(Direction direction) {
        if (isOver()) {
            return;
        }
        heroAct(hero.getPosition().next(direction));
        endTurn();
    }

    public void waitTurn() {
        if (isOver()) {
            return;
        }
        endTurn();
    }

    private void heroAct(Position target) {
        // monster there -> attack, else move
        dungeon.monsterAt(target).ifPresentOrElse(this::hit, () -> walkTo(target));
    }

    private void hit(Monster monster) {
        monster.takeHit(HERO_DAMAGE);
        if (monster.isDead()) {
            dungeon.removeMonster(monster);
            defeated++;
        }
    }

    private void walkTo(Position target) {
        Tile tile = dungeon.tileAt(target);
        if (!tile.letHeroIn(hero)) {
            return;
        }
        hero.moveTo(target);
        dungeon.takeItem(target).ifPresent(item -> item.pickUp(hero));
        tile.heroArrived(this);
    }

    private void endTurn() {
        if (state == GameState.PLAYING) {
            for (Monster m : dungeon.getMonsters()) {
                m.act(dungeon, hero, random);
                if (hero.isDead()) {
                    state = GameState.LOST;
                    break;
                }
            }
        }
        turn++;
    }

    void win() {
        state = GameState.WON;
    }

    public boolean isOver() {
        return state != GameState.PLAYING;
    }

    public GameState getState() {
        return state;
    }

    public Dungeon getDungeon() {
        return dungeon;
    }

    public Hero getHero() {
        return hero;
    }

    public int getTurn() {
        return turn;
    }

    public int getDefeated() {
        return defeated;
    }

    public int getRemaining() {
        return dungeon.getMonsters().size();
    }
}
