package model;

import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private static Game game(String level) {
        return new Game(level, new Random(1));
    }

    @Test
    void theRealLevelIsRead() {
        Game game = new Game(Levels.FIRST, new Random(1));
        assertEquals(15, game.getDungeon().getRows());
        assertEquals(25, game.getDungeon().getCols());
        assertEquals(new Position(1, 1), game.getHero().getPosition());
        assertEquals(4, game.getRemaining()); // 2 goblins + 2 ghosts
        assertEquals(Hero.MAX_LIVES, game.getHero().getLives());
    }

    @Test
    void heroStopsOnAWall() {
        Game game = game("""
                #####
                #H..#
                #####
                """);
        game.moveHero(Direction.UP);
        assertEquals(new Position(1, 1), game.getHero().getPosition());
        assertEquals(1, game.getTurn(), "the turn counts even if the hero didn't move");
    }

    @Test
    void doorStaysLockedWithoutKey() {
        Game game = game("""
                #####
                #HDE#
                #####
                """);
        game.moveHero(Direction.RIGHT);
        assertEquals(new Position(1, 1), game.getHero().getPosition());
        assertEquals(Look.LOCKED_DOOR, game.getDungeon().tileAt(new Position(1, 2)).look());
    }

    @Test
    void keyOpensTheDoorForTheWholeGame() {
        Game game = game("""
                ######
                #HKD.#
                ######
                """);
        game.moveHero(Direction.RIGHT); // picks the key
        assertEquals(1, game.getHero().getKeys());

        game.moveHero(Direction.RIGHT); // opens the door and goes on it
        assertEquals(new Position(1, 3), game.getHero().getPosition());
        assertEquals(0, game.getHero().getKeys());

        game.moveHero(Direction.RIGHT);
        game.moveHero(Direction.LEFT); // back on the door, no key needed
        assertEquals(new Position(1, 3), game.getHero().getPosition());
        assertEquals(Look.OPEN_DOOR, game.getDungeon().tileAt(new Position(1, 3)).look());
    }

    @Test
    void exitWinsAndThenNothingChanges() {
        Game game = game("""
                #####
                #HE.#
                #...#
                #g..#
                #####
                """);
        game.moveHero(Direction.RIGHT);
        assertEquals(GameState.WON, game.getState());

        int turn = game.getTurn();
        Position goblin = game.getDungeon().getMonsters().get(0).getPosition();
        game.moveHero(Direction.DOWN);
        game.waitTurn();
        assertEquals(turn, game.getTurn());
        assertEquals(new Position(1, 2), game.getHero().getPosition());
        assertEquals(goblin, game.getDungeon().getMonsters().get(0).getPosition());
    }

    @Test
    void itemsArePickedUp() {
        Game game = game("""
                #######
                #HGGP.#
                #######
                """);
        game.moveHero(Direction.RIGHT);
        game.moveHero(Direction.RIGHT);
        assertEquals(2 * Gold.VALUE, game.getHero().getGold());

        game.moveHero(Direction.RIGHT);
        assertEquals(Hero.MAX_LIVES, game.getHero().getLives(), "a potion never goes above 3");
        assertTrue(game.getDungeon().itemAt(new Position(1, 4)).isEmpty());
    }

    @Test
    void potionGivesBackOneLife() {
        Hero hero = new Hero(new Position(0, 0));
        hero.hurt(2);
        new Potion().pickUp(hero);
        assertEquals(2, hero.getLives());
    }

    @Test
    void goblinDiesAtTheFirstHitGhostAtTheSecond() {
        Game game = game("""
                #####
                #gHf#
                #####
                """);
        game.moveHero(Direction.LEFT);
        assertEquals(1, game.getDefeated());

        game.moveHero(Direction.RIGHT);
        assertEquals(1, game.getRemaining());
        game.moveHero(Direction.RIGHT);
        assertEquals(0, game.getRemaining());
        assertEquals(2, game.getDefeated());
        assertEquals(new Position(1, 2), game.getHero().getPosition(), "the hero stays in place when he hits");
    }

    @Test
    void ghostMovesTowardsTheHero() {
        Game game = game("""
                #######
                #H...f#
                #######
                """);
        game.waitTurn();
        assertEquals(new Position(1, 4), game.getDungeon().getMonsters().get(0).getPosition());
    }

    @Test
    void ghostTakesTheFirstCellInTheOrderUpRightDownLeft() {
        // up and left are both one step closer to the hero: up wins
        Game game = game("""
                #####
                #H..#
                #...#
                #..f#
                #####
                """);
        game.waitTurn();
        assertEquals(new Position(2, 3), game.getDungeon().getMonsters().get(0).getPosition());
    }

    @Test
    void ghostDoesNotMoveIfItCannotGetCloser() {
        // the only free cell (down) is further from the hero
        Game game = game("""
                #####
                #H#f#
                ###.#
                #####
                """);
        game.waitTurn();
        assertEquals(new Position(1, 3), game.getDungeon().getMonsters().get(0).getPosition());
    }

    @Test
    void monsterHitsTheHeroAndLivesStayBetween0And3() {
        Game game = game("""
                #####
                #Hf.#
                #####
                """);
        game.waitTurn();
        assertEquals(2, game.getHero().getLives());
        assertEquals(new Position(1, 2), game.getDungeon().getMonsters().get(0).getPosition());
        game.waitTurn();
        game.waitTurn();
        assertEquals(0, game.getHero().getLives());
        assertEquals(GameState.LOST, game.getState());
        game.waitTurn();
        assertEquals(0, game.getHero().getLives());
    }

    @Test
    void monstersStayOnTheFloorAndNeverShareACell() {
        Game game = new Game(Levels.FIRST, new Random(9));
        for (int i = 0; i < 300 && !game.isOver(); i++) {
            game.waitTurn();
            var monsters = game.getDungeon().getMonsters();
            assertEquals(monsters.size(), monsters.stream().map(Monster::getPosition).distinct().count());
            for (Monster m : monsters) {
                assertTrue(game.getDungeon().tileAt(m.getPosition()).letMonsterIn());
            }
        }
    }

    @Test
    void restartGivesANewGame() {
        Game game = game("""
                #####
                #HG.#
                #####
                """);
        game.moveHero(Direction.RIGHT);
        game.restart();
        assertEquals(0, game.getTurn());
        assertEquals(0, game.getHero().getGold());
        assertEquals(new Position(1, 1), game.getHero().getPosition());
    }

    @Test
    void theLevelCanBeFinished() {
        // bot that goes to the key then to the exit
        Game game = new Game(Levels.FIRST, new Random(3));
        Position key = new Position(3, 7);
        Position exit = new Position(13, 23);

        for (int i = 0; i < 500 && !game.isOver(); i++) {
            Position target = game.getHero().getKeys() == 0 && game.getHero().getPosition() != exit
                    && game.getDungeon().itemAt(key).isPresent() ? key : exit;
            Position hero = game.getHero().getPosition();
            game.moveHero(firstStep(game.getDungeon(), hero, target));

            Look under = game.getDungeon().tileAt(game.getHero().getPosition()).look();
            assertNotEquals(Look.WALL, under);
            assertNotEquals(Look.LOCKED_DOOR, under);
        }
        assertEquals(GameState.WON, game.getState());
    }

    // BFS
    private static Direction firstStep(Dungeon dungeon, Position from, Position to) {
        Map<Position, Direction> firstMove = new HashMap<>();
        Deque<Position> queue = new ArrayDeque<>();
        queue.add(from);
        firstMove.put(from, null);
        while (!queue.isEmpty()) {
            Position p = queue.poll();
            if (p.equals(to)) {
                return firstMove.get(p);
            }
            for (Direction d : Direction.values()) {
                Position n = p.next(d);
                if (!firstMove.containsKey(n) && dungeon.tileAt(n).look() != Look.WALL) {
                    firstMove.put(n, p.equals(from) ? d : firstMove.get(p));
                    queue.add(n);
                }
            }
        }
        throw new IllegalStateException("no path");
    }
}
