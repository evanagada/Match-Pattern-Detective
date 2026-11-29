
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.UUID;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MatchFileManager {

    private DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Save match information to CSV
    public void saveMatch(Match match) {

        File file = new File("data/matches.csv");

        try {

            // Create the data folder if it does not exist
            file.getParentFile().mkdirs();

            boolean fileExists = file.exists();

            try (FileWriter writer = new FileWriter(file, true)) {

                // Add headings if the file is new or empty
                if (!fileExists || file.length() == 0) {

                    writer.write("Match ID,Opponent,Match Date,Match Result,"
                            + "Total Rallies,Rallies Won,Rallies Lost,"
                            + "Unforced Errors,Rally Win Percentage,"
                            + "Rally Number,Shot Type,Court Area,"
                            + "Rally Result,Unforced Error\n");
                }

                // Generate a unique ID for this match
                String matchID = UUID.randomUUID().toString();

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

                    String[] data = {
                            matchID,
                            match.getOpponent(),
                            match.getMatchDate().format(formatter),
                            matchResult,
                            String.valueOf(match.getRallies().size()),
                            String.valueOf(match.getRalliesWon()),
                            String.valueOf(match.getRalliesLost()),
                            String.valueOf(match.getUnforcedErrors()),
                            String.format("%.2f",
                                    match.getRallyWinPercentage()) + "%",
                            String.valueOf(rally.getRallyNumber()),
                            rally.getShotType(),
                            rally.getCourtArea(),
                            rallyResult,
                            unforcedError
                    };

                    // Write the CSV row
                    for (int j = 0; j < data.length; j++) {

                        writer.write(escapeCSV(data[j]));

                        if (j < data.length - 1) {
                            writer.write(",");
                        }
                    }

                    writer.write("\n");
                }
            }

            IO.println("Match saved successfully!");

        } catch (IOException e) {
            IO.println("Error saving match.");
        }
    }

    // Escape special characters in CSV values
    private String escapeCSV(String value) {

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    // Separate CSV values while handling quoted commas
    private ArrayList<String> parseCSVLine(String line) {

        ArrayList<String> values = new ArrayList<String>();

        StringBuilder currentValue = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char character = line.charAt(i);

            if (character == '"') {

                if (insideQuotes && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    currentValue.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (character == ',' && !insideQuotes) {

                values.add(currentValue.toString());
                currentValue.setLength(0);

            } else {
                currentValue.append(character);
            }
        }

        values.add(currentValue.toString());

        return values;
    }

    // Load saved matches from CSV
    public ArrayList<Match> loadMatches() {

        ArrayList<Match> matches = new ArrayList<Match>();

        File file = new File("data/matches.csv");

        if (!file.exists()) {
            return matches;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            // Skip the column headings
            String line = reader.readLine();

            String currentMatchID = "";
            Match currentMatch = null;

            while ((line = reader.readLine()) != null) {

                ArrayList<String> data = parseCSVLine(line);

                if (data.size() != 14) {
                    continue;
                }

                try {

                    String matchID = data.get(0);

                    String opponent = data.get(1);

                    LocalDate matchDate = LocalDate.parse(
                            data.get(2), formatter
                    );

                    boolean matchWon;

                    if (data.get(3).equals("Won")) {
                        matchWon = true;
                    } else if (data.get(3).equals("Lost")) {
                        matchWon = false;
                    } else {
                        continue;
                    }

                    int rallyNumber = Integer.parseInt(data.get(9));

                    String shotType = data.get(10);
                    String courtArea = data.get(11);

                    boolean rallyWon;

                    if (data.get(12).equals("Won")) {
                        rallyWon = true;
                    } else if (data.get(12).equals("Lost")) {
                        rallyWon = false;
                    } else {
                        continue;
                    }

                    boolean unforcedError;

                    if (data.get(13).equals("Yes")) {
                        unforcedError = true;
                    } else if (data.get(13).equals("No")) {
                        unforcedError = false;
                    } else {
                        continue;
                    }

                    // Start a new match when the ID changes
                    if (!matchID.equals(currentMatchID)) {

                        currentMatch = new Match(
                                opponent,
                                matchDate,
                                matchWon
                        );

                        matches.add(currentMatch);
                        currentMatchID = matchID;
                    }

                    // Reconstruct the rally
                    Rally rally = new Rally(
                            rallyNumber,
                            shotType,
                            courtArea,
                            rallyWon,
                            unforcedError
                    );

                    currentMatch.addRally(rally);

                } catch (Exception e) {
                    IO.println("Skipping an invalid CSV row.");
                }
            }

        } catch (IOException e) {
            IO.println("Error loading saved matches.");
        }

        return matches;
    }
}
