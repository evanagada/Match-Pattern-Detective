
public class Rally {

    private int rallyNumber;
    private String shotType;
    private String courtArea;
    private boolean won;
    private boolean unforcedError;

    public Rally(int rallyNumber, String shotType, String courtArea, boolean won, boolean unforcedError) {
        this.rallyNumber = rallyNumber;
        this.shotType = shotType;
        this.courtArea = courtArea;
        this.won = won;
        this.unforcedError = unforcedError;
    }

    public int getRallyNumber() {
        return rallyNumber;
    }

    public String getShotType() {
        return shotType;
    }

    public String getCourtArea() {
        return courtArea;
    }

    public boolean isWon() {
        return won;
    }

    public boolean isUnforcedError() {
        return unforcedError;
    }
}
