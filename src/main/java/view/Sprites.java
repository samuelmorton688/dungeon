package view;

import javafx.scene.paint.Color;
import model.Look;

import java.util.EnumMap;
import java.util.Map;

final class Sprites {

    static final Color HERO = Color.rgb(80, 160, 255);
    static final Color BACKGROUND = Color.rgb(20, 20, 25);

    private static final Map<Look, Color> COLORS = new EnumMap<>(Map.of(
            Look.WALL, Color.rgb(70, 60, 55),
            Look.FLOOR, Color.rgb(170, 160, 140),
            Look.LOCKED_DOOR, Color.rgb(120, 70, 20),
            Look.OPEN_DOOR, Color.rgb(200, 150, 90),
            Look.EXIT, Color.rgb(60, 200, 90),
            Look.KEY, Color.rgb(250, 220, 40),
            Look.GOLD, Color.rgb(255, 180, 0),
            Look.POTION, Color.rgb(230, 60, 200),
            Look.GOBLIN, Color.rgb(40, 140, 40),
            Look.GHOST, Color.rgb(235, 235, 255)));

    private static final Map<Look, String> LETTERS = new EnumMap<>(Map.of(
            Look.LOCKED_DOOR, "D",
            Look.OPEN_DOOR, "",
            Look.EXIT, "E",
            Look.KEY, "K",
            Look.GOLD, "$",
            Look.POTION, "+",
            Look.GOBLIN, "g",
            Look.GHOST, "f"));

    private Sprites() {
    }

    static Color color(Look look) {
        return COLORS.get(look);
    }

    static String letter(Look look) {
        return LETTERS.getOrDefault(look, "");
    }
}
