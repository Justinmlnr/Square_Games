package square_games_api;

import java.util.UUID;

public record GameResponse(
    UUID id,
    String gameType,
    String GameName,
    Object game
) {
}