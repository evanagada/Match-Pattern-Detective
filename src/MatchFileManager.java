
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MatchFileManager {

    private DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Save match information to CSV
    public void saveMatch(Match match) {

        try {
            File file = new File("data/matches.csv");

            boolean fileExists = file.exists();

            FileWriter writer = new FileWriter(file, true);

            // Add headings if the file is new or empty
            if (!fileExists || file.length() == 0) {

                writer.write("Match ID,Opponent,Match Date,Match Result,"
                        + "Total Rallies,Rallies Won,Rallies Lost,"
                        + "Unforced Errors,Rally Win Percentage,"
                        + "Rally Number,Shot Type,Court Area,"
                        + "Rally Result,Unforced Error\n");
            }

            // Generate a unique ID for this match
            String matchID = String.valueOf(System.currentTimeMillis());

            // Save each rally as a separate row
            for (int i = 0; i < match.getRallies().size(); i++) {

                Rally rally = match.getRallies().get(i);

                String matchResult;
                String rallyResult;
                String unforcedError;

                if (match.isWon()) {
                    matchResult = "Won";
                } else {
                    matchResult = "Lost";
                }

                if (rally.isWon()) {
                    rallyResult = "Won";
                } else {
                    rallyResult = "Lost";
                }

                if (rally.isUnforcedError()) {
                    unforcedError = "Yes";
                } else {
                    unforcedError = "No";
                }

                writer.write(
                        matchID + ","
                                + match.getOpponent() + ","
                                + match.getMatchDate().format(formatter) + ","
                                + matchResult + ","
                                + match.getRallies().size() + ","
                                + match.getRalliesWon() + ","
                                + match.getRalliesLost() + ","
                                + match.getUnforcedErrors() + ","
                                + String.format("%.2f",
                                match.getRallyWinPercentage()) + "%,"
                                + rally.getRallyNumber() + ","
                                + rally.getShotType() + ","
                                + rally.getCourtArea() + ","
                                + rallyResult + ","
                                + unforcedError + "\n"
                );
            }

            writer.close();

            IO.println("Match saved successfully!");

        } catch (IOException e) {
            IO.println("Error saving match.");
        }
    }

    // Load saved matches from CSV
    public ArrayList<Match> loadMatches() {

        ArrayList<Match> matches = new ArrayList<Match>();

        File file = new File("data/matches.csv");

        if (!file.exists()) {
            return matches;
        }

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader(file)
            );

            String line = reader.readLine();

            // Skip the column headings
            String currentMatchID = "";
            Match currentMatch = null;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 14) {
                    continue;
                }

                String matchID = data[0];

                // Start a new match when the ID changes
                if (!matchID.equals(currentMatchID)) {

                    String opponent = data[1];
                    LocalDate matchDate = LocalDate.parse(
                            data[2], formatter
                    );

                    boolean matchWon;

                    if (data[3].equals("Won")) {
                        matchWon = true;
                    } else {
                        matchWon = false;
                    }

                    currentMatch = new Match(
                            opponent,
                            matchDate,
                            matchWon
                    );

                    matches.add(currentMatch);
                    currentMatchID = matchID;
                }

                // Reconstruct the rally
                int rallyNumber = Integer.parseInt(data[9]);

                String shotType = data[10];
                String courtArea = data[11];

                boolean rallyWon;

                if (data[12].equals("Won")) {
                    rallyWon = true;
                } else {
                    rallyWon = false;
                }

                boolean unforcedError;

                if (data[13].equals("Yes")) {
                    unforcedError = true;
                } else {
                    unforcedError = false;
                }

                Rally rally = new Rally(
                        rallyNumber,
                        shotType,
                        courtArea,
                        rallyWon,
                        unforcedError
                );

                currentMatch.addRally(rally);
            }

            reader.close();

        } catch (IOException e) {
            IO.println("Error loading saved matches.");
        } catch (Exception e) {
            IO.println("Error reading match data.");
        }

        return matches;
    }
}
