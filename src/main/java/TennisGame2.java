import java.util.Objects;

public class TennisGame2 implements TennisGame
{
    private static final String[] POINT_SCORES = {"Love", "Fifteen", "Thirty", "Forty"};

    private final static int TIE_DEUCE_THRESHOLD = 3;

    public int player1Score = 0;
    public int player2Score = 0;
    
    public String P1res = "";
    public String P2res = "";
    private String player1Name;
    private String player2Name;

    public TennisGame2(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
    }

    @Override
    public String getScore(){
        String score = "";

        if (isTie() && player1Score >= TIE_DEUCE_THRESHOLD)
            return "Deuce";

        if (isTie())
        {
            score = toTennisPointScore(player1Score);
            score += "-All";
            return score;
        }

        if (player1Score > 0 && player2Score ==0) // middle + second player is zero
        {
            if (player1Score ==1)
                P1res = "Fifteen";
            if (player1Score ==2)
                P1res = "Thirty";
            if (player1Score ==3)
                P1res = "Forty";
            
            P2res = "Love";
            score = P1res + "-" + P2res;
        }
        if (player2Score > 0 && player1Score ==0) // middle + player 1 zero
        {
            if (player2Score ==1)
                P2res = "Fifteen";
            if (player2Score ==2)
                P2res = "Thirty";
            if (player2Score ==3)
                P2res = "Forty";
            
            P1res = "Love";
            score = P1res + "-" + P2res;
        }
        
        if (player1Score > player2Score && player1Score < 4) // player one has more + middle but player 1 more than 1, and player 2 more than one,
        {
            if (player1Score ==2)
                P1res="Thirty";
            if (player1Score ==3)
                P1res="Forty";
            if (player2Score ==1)
                P2res="Fifteen";
            if (player2Score ==2)
                P2res="Thirty";
            score = P1res + "-" + P2res;
        }
        if (player2Score > player1Score && player2Score < 4) // player 2 has more + middle  but player 1 more than 1, and player 2 more than one
        {
            if (player2Score ==2)
                P2res="Thirty";
            if (player2Score ==3)
                P2res="Forty";
            if (player1Score ==1)
                P1res="Fifteen";
            if (player1Score ==2)
                P1res="Thirty";
            score = P1res + "-" + P2res;
        }
        
        if (player1Score > player2Score && player2Score >= 3) // End Game + player 1 more + player 2 score 3 or more
        {
            score = "Advantage player1";
        }
        
        if (player2Score > player1Score && player1Score >= 3) // End Game + player 2 more + player 1 score 3 or more
        {
            score = "Advantage player2";
        }
        
        if (player1Score >=4 && player2Score >=0 && (player1Score - player2Score)>=2)// End Game + diff more than 2 + win player 1
        {
            score = "Win for player1";
        }
        if (player2Score >=4 && player1Score >=0 && (player2Score - player1Score)>=2)// End Game + diff more than 2 + win player 2
        {
            score = "Win for player2";
        }
        return score;
    }

    private boolean isTie() {
        return player1Score == player2Score;
    }

    private String toTennisPointScore(int playerScore) {
        if (playerScore < 0 || playerScore >= POINT_SCORES.length) {
            throw new IllegalArgumentException("Invalid point score: " + playerScore);
        }

        return POINT_SCORES[playerScore];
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
