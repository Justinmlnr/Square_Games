package square_games_api;

import java.util.Locale;
import java.util.UUID;

public interface GameService {

    GameResponse createGame(GameCreationParams params, Locale locale);

    GameResponse getGame(UUID gameId);
}