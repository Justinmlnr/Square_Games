package square_games_api;

import org.springframework.web.bind.annotation.*;

import java.util.Locale;
import java.util.UUID;

@RestController
@RequestMapping("/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping
    public GameResponse createGame(
        @RequestBody GameCreationParams params,
        Locale locale
    ) {
        return gameService.createGame(params, locale);
    }

    @GetMapping("/{gameId}")
    public GameResponse getGame(@PathVariable UUID gameId) {
        return gameService.getGame(gameId);
    }
}