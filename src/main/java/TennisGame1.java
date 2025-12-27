
public class TennisGame1 implements TennisGame {

    private static final String[] POINT_SCORES = {"Love", "Fifteen", "Thirty", "Forty"};

    private static final String DEUCE = "Deuce";
    private static final int TIE_DEUCE_THRESHOLD = 3;
    private static final String TIE_KEYWORD = "All";
    private static final String TIE_DELIMITER = "-";

    private static final int END_GAME_THRESHOLD = 4;

    private static final String ADVANTAGE_KEYWORD = "Advantage";
    private static final String ADVANTAGE_DELIMITER = " ";

    private static final String WIN_KEYWORD = "Win for";
    private static final String WIN_DELIMITER = " ";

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
        if (isTieDeuceThresholdReached())
            return DEUCE;

        return toTennisPointScore(player1Score) + TIE_DELIMITER + TIE_KEYWORD;
    }

    private boolean isTieDeuceThresholdReached() {
        return player1Score >= TIE_DEUCE_THRESHOLD;
    }

    private boolean isEndGame() {
        return isEndGameThresholdReached(player1Score) || isEndGameThresholdReached(player2Score);
    }

    private boolean isEndGameThresholdReached(int player1Score) {
        return player1Score >= END_GAME_THRESHOLD;
    }

    private String getEndGameScore() {
        int diff = player1Score - player2Score;

        if (diff == 1) return ADVANTAGE_KEYWORD + ADVANTAGE_DELIMITER + "player1";
        if (diff == -1) return ADVANTAGE_KEYWORD + ADVANTAGE_DELIMITER + "player2";
        return diff >= 2 ? WIN_KEYWORD + WIN_DELIMITER +  "player1" : WIN_KEYWORD + WIN_DELIMITER + "player2";
    }

    private String getMiddleGameScore() {
        // we can here use string builder too
        return toTennisPointScore(player1Score) + "-" + toTennisPointScore(player2Score);
    }

    private String toTennisPointScore(int playerScore) {
        if (playerScore < 0 || playerScore >= POINT_SCORES.length) {
            throw new IllegalArgumentException("Invalid point score: " + playerScore);
        }

        return POINT_SCORES[playerScore];
    }
}
