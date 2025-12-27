import java.util.Objects;

public class TennisGame2 implements TennisGame
{
    private static final String[] POINT_SCORES = {"Love", "Fifteen", "Thirty", "Forty"};

    private final static int TIE_DEUCE_THRESHOLD = 3;
    private static final String DEUCE = "Deuce";

    public int player1Score = 0;
    public int player2Score = 0;
    
    private String player1Name;
    private String player2Name;

    public TennisGame2(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
    }

    @Override
    public String getScore(){
        if (isTie())
            return getTieScore();

        if (isMiddleGame())
            return getMiddleGameScore();

        return getEndGameScore();
    }

    private boolean isTie() {
        return player1Score == player2Score;
    }

    private String getTieScore() {
        if (player1Score >= TIE_DEUCE_THRESHOLD)
            return DEUCE;

        return toTennisPointScore(player1Score) + "-All";
    }

    private String getMiddleGameScore() {
        return toTennisPointScore(player1Score) + "-" + toTennisPointScore(player2Score);
    }

    private String toTennisPointScore(int playerScore) {
        if (playerScore < 0 || playerScore >= POINT_SCORES.length) {
            throw new IllegalArgumentException("Invalid point score: " + playerScore);
        }

        return POINT_SCORES[playerScore];
    }

    private boolean isMiddleGame() {
        return player1Score < 4 && player2Score < 4;
    }

    private String getEndGameScore() {
        int diff = player1Score - player2Score;

        /// TODO: fix the static player names with the class player names variables, with fixing tests
        return switch (diff) {
            case 1  -> advantage("player1");
            case -1 -> advantage("player2");
            default -> diff >= 2 ? win("player1") : win("player2");
        };
    }

    private String advantage(String playerName) {
        return "Advantage " + playerName;
    }

    private String win(String playerName) {
        return "Win for " + playerName;
    }

    @Override
    public void wonPoint(String player) {
        /// TODO: check if the passed player name is not existed and throw + Adding tests
        if (Objects.equals(player, "player1"))
            increasePlayer1Score();
        else
            increasePlayer2Score();
    }

    public void increasePlayer1Score(){
        player1Score++;
    }

    public void increasePlayer2Score(){
        player2Score++;
    }
}
