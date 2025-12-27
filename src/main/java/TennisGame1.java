
public class TennisGame1 implements TennisGame {
    
    private int m_score1 = 0;
    private int m_score2 = 0;
    private String player1Name;
    private String player2Name;

    public TennisGame1(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
    }

    public void wonPoint(String playerName) {
        if (!playerName.equals(player1Name) && !playerName.equals(player2Name)){
            throwInvalidPlayerNameException();
        }

        if (playerName.equals(player1Name))
            m_score1 += 1;
        else
            m_score2 += 1;
    }

    private static void throwInvalidPlayerNameException() {
        throw new RuntimeException("Invalid Player Name");
    }

    public String getScore() {
        String score = "";
        int tempScore=0;

        if (isTie())
        {
            score = getTiedScore();
        }
        else if (isEndGame())
        {
            score = getEndGameScore();
        }
        else
        {
            score = getMiddleGameScore(score);
        }
        return score;
    }

    private String getMiddleGameScore(String score) {
        int tempScore;
        for (int i = 1; i<3; i++)
        {
            if (i==1) tempScore = m_score1;
            else { score +="-"; tempScore = m_score2;}
            switch(tempScore)
            {
                case 0:
                    score +="Love";
                    break;
                case 1:
                    score +="Fifteen";
                    break;
                case 2:
                    score +="Thirty";
                    break;
                case 3:
                    score +="Forty";
                    break;
            }
        }
        return score;
    }

    private String getEndGameScore() {
        int diff = m_score1 - m_score2;

        if (diff == 1) return "Advantage player1";
        if (diff == -1) return "Advantage player2";
        return diff >= 2 ? "Win for player1" : "Win for player2";
    }

    private boolean isEndGame() {
        return m_score1 >= 4 || m_score2 >= 4;
    }

    private boolean isTie() {
        return m_score1 == m_score2;
    }

    private String getTiedScore() {
        return switch (m_score1) {
            case 0 -> "Love-All";
            case 1 -> "Fifteen-All";
            case 2 -> "Thirty-All";
            default -> "Deuce";
        };
    }
}
