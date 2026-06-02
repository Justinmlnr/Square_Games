package square_games_api;

import fr.le_campus_numerique.square_games.engine.Game;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

@Service
public class GameServiceImpl implements GameService {

    private final Map<String, GamePlugin> gamePlugins = new HashMap<>();
    private final GameDao gameDao;

    public GameServiceImpl(List<GamePlugin> plugins, GameDao gameDao) {
    this.gameDao = gameDao;

    for (GamePlugin plugin : plugins) {
        gamePlugins.put(plugin.getId(), plugin);
    }
}

    @Override
    public GameResponse createGame(GameCreationParams params, Locale locale) {
        GamePlugin plugin = gamePlugins.get(params.gameType());

        if (plugin == null) {
            throw new IllegalArgumentException("Type de jeu non supporté : " + params.gameType());
        }

        int playerCount = params.playerCount() != null
            ? params.playerCount()
            : plugin.getDefaultPlayerCount();

        int boardSize = params.boardSize() != null
            ? params.boardSize()
            : plugin.getDefaultBoardSize();

        Game game = plugin.createGame(playerCount, boardSize);

        UUID gameId = UUID.randomUUID();

        GameResponse response = new GameResponse(
            gameId,
            plugin.getId(),
            plugin.getName(locale),
            game
        );

        gameDao.save(response);

        return response;
    }

    @Override
    public GameResponse getGame(UUID gameId) {
        GameResponse game = gameDao.findById(gameId);

        if (game == null) {
            throw new IllegalArgumentException("Partie introuvable : " + gameId);
        }

        return game;
    }
}