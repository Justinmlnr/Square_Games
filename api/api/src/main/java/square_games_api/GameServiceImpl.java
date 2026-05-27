package square_games_api;

import fr.le_campus_numerique.square_games.engine.Game;
import fr.le_campus_numerique.square_games.engine.tictactoe.TicTacToeGameFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class GameServiceImpl implements GameService {

    private final TicTacToeGameFactory ticTacToeGameFactory = new TicTacToeGameFactory();

    private final Map<UUID, GameResponse> games = new HashMap<>();

    @Override
    public GameResponse createGame(GameCreationParams params) {
        if (!params.gameType().equalsIgnoreCase("tictactoe")) {
            throw new IllegalArgumentException("Type de jeu non supporté : " + params.gameType());
        }

        Game game = ticTacToeGameFactory.createGame(
            params.playerCount(),
            params.boardSize()
        );

        UUID gameId = UUID.randomUUID();

        GameResponse response = new GameResponse(
            gameId,
            ticTacToeGameFactory.getGameFactoryId(),
            game
        );

        games.put(gameId, response);

        return response;
    }

    @Override
    public GameResponse getGame(UUID gameId) {
        GameResponse game = games.get(gameId);

        if (game == null) {
            throw new IllegalArgumentException("Partie introuvable : " + gameId);
        }

        return game;
    }
}