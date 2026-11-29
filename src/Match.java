
import java.time.LocalDate;
import java.util.ArrayList;

public class Match {

    private String opponent;
    private LocalDate matchDate;
    private boolean won;
    private ArrayList<Rally> rallies;

    public Match(String opponent, LocalDate matchDate, boolean won) {
        this.opponent = opponent;
        this.matchDate = matchDate;
        this.won = won;
        this.rallies = new ArrayList<Rally>();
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

    public void addRally(Rally rally) {
        rallies.add(rally);
    }

    public ArrayList<Rally> getRallies() {
        return rallies;
    }
}
