
public class TennisGame1 implements TennisGame {
    
    private int player1Score = 0;
    private int player2Score = 0;
    private final String player1Name;
    private final String player2Name;

    public TennisGame1(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
    }

    @Override
    public void wonPoint(String playerName) {
        if (!playerName.equals(player1Name) && !playerName.equals(player2Name)){
            throwInvalidPlayerNameException();
        }

        if (playerName.equals(player1Name))
            player1Score += 1;
        else
            player2Score += 1;
    }

    private static void throwInvalidPlayerNameException() {
        throw new RuntimeException("Invalid Player Name");
    }

    @Override
    public String getScore() {
        if (isTie())
            return getTiedScore();

        if (isEndGame())
            return getEndGameScore();

        return getMiddleGameScore();
    }

    private boolean isTie() {
        return player1Score == player2Score;
    }

    private String getTiedScore() {
        return switch (player1Score) {
            case 0 -> "Love-All";
            case 1 -> "Fifteen-All";
            case 2 -> "Thirty-All";
            default -> "Deuce";
        };
    }

    private boolean isEndGame() {
        return player1Score >= 4 || player2Score >= 4;
    }

    private String getEndGameScore() {
        int diff = player1Score - player2Score;

        if (diff == 1) return "Advantage player1";
        if (diff == -1) return "Advantage player2";
        return diff >= 2 ? "Win for player1" : "Win for player2";
    }

    private String getMiddleGameScore() {
        // we can here use string builder too
        return totMiddleGameTennisScore(player1Score) + "-" + totMiddleGameTennisScore(player2Score);
    }

    private String totMiddleGameTennisScore(int playerScore) {
        return switch (playerScore) {
            case 0 -> "Love";
            case 1 -> "Fifteen";
            case 2 -> "Thirty";
            case 3 -> "Forty";
            default -> throw new IllegalArgumentException("Invalid middle-game score: " + playerScore);
        };
    }
}
