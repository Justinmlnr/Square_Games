package square_games_api;

public record GameCreationParams(
    String gameType,
    int playerCount,
    int boardSize
) {
}