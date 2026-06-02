package square_games_api;

import fr.le_campus_numerique.square_games.engine.Game;

import java.util.Locale;

public interface GamePlugin {

    String getId();

    String getName(Locale locale);

    int getDefaultPlayerCount();

    int getDefaultBoardSize();

    Game createGame(int playerCount, int boardSize);

    default Game createGame() {
        return createGame(getDefaultPlayerCount(), getDefaultBoardSize());
    }
}