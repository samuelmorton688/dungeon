package view;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import model.Game;
import model.GameState;
import model.Hero;

import java.util.EnumMap;
import java.util.Map;

class SidePanel extends VBox {

    private static final Map<GameState, String> MESSAGES = new EnumMap<>(Map.of(
            GameState.PLAYING, "Partie en cours",
            GameState.WON, "GAGNÉ ! Le héros est sorti",
            GameState.LOST, "PERDU... plus de vie"));

    private final Game game;
    private final Label turn = label(22);
    private final Label lives = label(22);
    private final Label keysAndGold = label(22);
    private final Label monsters = label(22);
    private final Label message = label(26);

    SidePanel(Game game, double width) {
        super(14);
        this.game = game;
        setPrefWidth(width);
        setPadding(new Insets(30));
        setBackground(Background.fill(Sprites.BACKGROUND));

        Label help = label(16);
        help.setText("""
                Flèches : se déplacer / attaquer
                Espace : attendre
                R : recommencer
                Échap : quitter""");
        message.setTextFill(Color.GOLD);
        getChildren().addAll(turn, lives, keysAndGold, monsters, message, help);
    }

    void update() {
        Hero hero = game.getHero();
        turn.setText("Tour : " + game.getTurn());
        lives.setText("Vies : " + hero.getLives() + " / " + Hero.MAX_LIVES);
        keysAndGold.setText("Clés : " + hero.getKeys() + "    Or : " + hero.getGold());
        monsters.setText("Monstres vaincus : " + game.getDefeated() + "\nMonstres restants : " + game.getRemaining());
        message.setText(MESSAGES.get(game.getState()));
    }

    private static Label label(double size) {
        Label label = new Label();
        label.setFont(Font.font(size));
        label.setTextFill(Color.WHITE);
        return label;
    }
}
