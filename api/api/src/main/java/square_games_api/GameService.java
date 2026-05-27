package square_games_api;

import java.util.UUID;

public interface GameService {

    GameResponse createGame(GameCreationParams params);

    GameResponse getGame(UUID gameId);
}