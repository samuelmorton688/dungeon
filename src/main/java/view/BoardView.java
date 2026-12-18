package view;

import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import model.Dungeon;
import model.Game;
import model.Look;
import model.Monster;
import model.Position;

class BoardView extends Canvas {

    private final Game game;
    private final double cell;

    BoardView(Game game, double cellSize) {
        super(game.getDungeon().getCols() * cellSize, game.getDungeon().getRows() * cellSize);
        this.game = game;
        this.cell = cellSize;
    }

    void draw() {
        GraphicsContext gc = getGraphicsContext2D();
        gc.setTextAlign(TextAlignment.CENTER);
        gc.setTextBaseline(VPos.CENTER);
        gc.setFont(Font.font("Consolas", FontWeight.BOLD, cell * 0.6));

        Dungeon dungeon = game.getDungeon();
        for (int r = 0; r < dungeon.getRows(); r++) {
            for (int c = 0; c < dungeon.getCols(); c++) {
                Position p = new Position(r, c);
                Look tile = dungeon.tileAt(p).look();
                gc.setFill(Sprites.color(tile));
                gc.fillRect(c * cell, r * cell, cell, cell);
                letter(gc, p, Sprites.letter(tile), Color.WHITE);
                dungeon.itemAt(p).ifPresent(item -> token(gc, p, item.look(), cell * 0.25));
            }
        }
        for (Monster m : dungeon.getMonsters()) {
            token(gc, m.getPosition(), m.look(), cell * 0.4);
        }

        Position h = game.getHero().getPosition();
        gc.setFill(Sprites.HERO);
        gc.fillOval(h.col() * cell + cell * 0.1, h.row() * cell + cell * 0.1, cell * 0.8, cell * 0.8);
        letter(gc, h, "H", Color.WHITE);
    }

    private void token(GraphicsContext gc, Position p, Look look, double radius) {
        double cx = p.col() * cell + cell / 2;
        double cy = p.row() * cell + cell / 2;
        gc.setFill(Sprites.color(look));
        gc.fillOval(cx - radius, cy - radius, 2 * radius, 2 * radius);
        letter(gc, p, Sprites.letter(look), Color.BLACK);
    }

    private void letter(GraphicsContext gc, Position p, String text, Color color) {
        gc.setFill(color);
        gc.fillText(text, p.col() * cell + cell / 2, p.row() * cell + cell / 2);
    }
}
