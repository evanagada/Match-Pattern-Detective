
import java.time.LocalDate;

public class Match {

    private String opponent;
    private LocalDate matchDate;
    private boolean won;

    public Match(String opponent, LocalDate matchDate, boolean won) {
        this.opponent = opponent;
        this.matchDate = matchDate;
        this.won = won;
    }

    public String getOpponent() {
        return opponent;
    }

    public LocalDate getMatchDate() {
        return matchDate;
    }

    public boolean isWon() {
        return won;
    }
}

