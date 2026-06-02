package square_games_api;

import java.util.Collection;
import java.util.UUID;

public interface GameDao {

    void save(GameResponse game);

    GameResponse findById(UUID id);

    Collection<GameResponse> findAll();
}