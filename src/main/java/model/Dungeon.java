package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Dungeon {

    private final Tile[][] tiles;
    private final Map<Position, Item> items = new HashMap<>();
    private final List<Monster> monsters = new ArrayList<>();

    public Dungeon(Tile[][] tiles) {
        this.tiles = tiles;
    }

    public int getRows() {
        return tiles.length;
    }

    public int getCols() {
        return tiles[0].length;
    }

    public boolean isInside(Position p) {
        return p.row() >= 0 && p.row() < getRows() && p.col() >= 0 && p.col() < getCols();
    }

    public Tile tileAt(Position p) {
        return isInside(p) ? tiles[p.row()][p.col()] : new Wall();
    }

    void putItem(Position p, Item item) {
        items.put(p, item);
    }

    public Optional<Item> itemAt(Position p) {
        return Optional.ofNullable(items.get(p));
    }

    Optional<Item> takeItem(Position p) {
        return Optional.ofNullable(items.remove(p));
    }

    void addMonster(Monster monster) {
        monsters.add(monster);
    }

    void removeMonster(Monster monster) {
        monsters.remove(monster);
    }

    public Optional<Monster> monsterAt(Position p) {
        return monsters.stream().filter(m -> m.getPosition().equals(p)).findFirst();
    }

    public List<Monster> getMonsters() {
        return List.copyOf(monsters);
    }

    List<Position> cellsAMonsterCanReach(Position from) {
        return Arrays.stream(Direction.values())
                .map(from::next)
                .filter(p -> tileAt(p).letMonsterIn())
                .filter(p -> monsterAt(p).isEmpty())
                .toList();
    }
}
