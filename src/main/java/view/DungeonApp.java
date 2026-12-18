package view;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Screen;
import javafx.stage.Stage;
import model.Direction;
import model.Game;

import java.util.Map;

public class DungeonApp extends Application {

    private static final double PANEL_WIDTH = 420;

    private static final Map<KeyCode, Direction> ARROWS = Map.of(
            KeyCode.UP, Direction.UP,
            KeyCode.RIGHT, Direction.RIGHT,
            KeyCode.DOWN, Direction.DOWN,
            KeyCode.LEFT, Direction.LEFT);

    @Override
    public void start(Stage stage) {
        Game game = Game.standard();

        // cell size so everything fits
        Rectangle2D screen = Screen.getPrimary().getBounds();
        double cell = Math.floor(Math.min(
                (screen.getWidth() - PANEL_WIDTH) / game.getDungeon().getCols(),
                screen.getHeight() / game.getDungeon().getRows()));

        BoardView board = new BoardView(game, cell);
        SidePanel panel = new SidePanel(game, PANEL_WIDTH);

        StackPane center = new StackPane(board);
        center.setAlignment(Pos.CENTER);
        BorderPane root = new BorderPane(center);
        root.setRight(panel);
        root.setBackground(Background.fill(Sprites.BACKGROUND));

        Scene scene = new Scene(root);
        scene.setOnKeyPressed(e -> {
            KeyCode key = e.getCode();
            if (ARROWS.containsKey(key)) {
                game.moveHero(ARROWS.get(key));
            } else if (key == KeyCode.SPACE) {
                game.waitTurn();
            } else if (key == KeyCode.R) {
                game.restart();
            } else if (key == KeyCode.ESCAPE) {
                Platform.exit();
            }
            board.draw();
            panel.update();
        });

        board.draw();
        panel.update();

        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
