
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class MatchFileManager {

    public void saveMatch(Match match) {

        try {
            File file = new File("data/matches.csv");

            boolean fileExists = file.exists();

            FileWriter writer = new FileWriter(file, true);

            // Add column headings if the file is new or empty
            if (!fileExists || file.length() == 0) {

                writer.write("Opponent,Match Date,Match Result,"
                        + "Total Rallies,Rallies Won,Rallies Lost,"
                        + "Unforced Errors,Rally Win Percentage,"
                        + "Rally Number,Shot Type,Court Area,"
                        + "Rally Result,Unforced Error\n");
            }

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
                        match.getOpponent() + ","
                                + match.getMatchDate().format(
                                DateTimeFormatter.ofPattern("dd-MM-yyyy")
                        ) + ","
                                + matchResult + ","
                                + match.getRallies().size() + ","
                                + match.getRalliesWon() + ","
                                + match.getRalliesLost() + ","
                                + match.getUnforcedErrors() + ","
                                + String.format("%.2f", match.getRallyWinPercentage()) + "%,"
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
}
