package model;

class LevelParser {

    private final Dungeon dungeon;
    private Hero hero;

    LevelParser(String text) {
        String[] lines = text.strip().split("\\R");
        Tile[][] tiles = new Tile[lines.length][lines[0].length()];
        dungeon = new Dungeon(tiles);

        for (int r = 0; r < lines.length; r++) {
            for (int c = 0; c < lines[r].length(); c++) {
                tiles[r][c] = read(lines[r].charAt(c), new Position(r, c));
            }
        }
        if (hero == null) {
            throw new IllegalArgumentException("the level has no hero (H)");
        }
    }

    private Tile read(char c, Position p) {
        switch (c) {
            case '#':
                return new Wall();
            case 'D':
                return new Door();
            case 'E':
                return new Exit();
            case '.':
                break;
            case 'H':
                hero = new Hero(p);
                break;
            case 'K':
                dungeon.putItem(p, new Key());
                break;
            case 'G':
                dungeon.putItem(p, new Gold());
                break;
            case 'P':
                dungeon.putItem(p, new Potion());
                break;
            case 'g':
                dungeon.addMonster(new Goblin(p));
                break;
            case 'f':
                dungeon.addMonster(new Ghost(p));
                break;
            default:
                throw new IllegalArgumentException("unknown character '" + c + "' at " + p);
        }
        return new Floor();
    }

    Dungeon dungeon() {
        return dungeon;
    }

    Hero hero() {
        return hero;
    }
}
