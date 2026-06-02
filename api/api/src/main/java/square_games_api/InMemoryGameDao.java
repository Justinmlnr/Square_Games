package square_games_api;

import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Repository
public class InMemoryGameDao implements GameDao {

    private final Map<UUID, GameResponse> games = new HashMap<>();

    @Override
    public void save(GameResponse game) {
        games.put(game.id(), game);
    }

    @Override
    public GameResponse findById(UUID id) {
        return games.get(id);
    }

    @Override
    public Collection<GameResponse> findAll() {
        return games.values();
    }
}