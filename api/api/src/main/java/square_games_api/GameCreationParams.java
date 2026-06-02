package square_games_api;

public record GameCreationParams(
    String gameType,
    Integer playerCount,
    Integer boardSize
) {
}