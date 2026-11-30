
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class Main {

    void main() {

        boolean running = true;

        while (running) {

            IO.println("\n===============================");
            IO.println("     MATCH PATTERN DETECTIVE");
            IO.println("===============================");

            IO.println("1. Record a New Match");
            IO.println("2. View Match History");
            IO.println("3. View Overall Statistics");
            IO.println("4. Analyze Performance Patterns");
            IO.println("5. Generate Performance Report");
            IO.println("6. Exit");

            IO.println("\nEnter your choice:");
            String choice = IO.readln().trim();

            while (choice.isEmpty()) {
                choice = IO.readln().trim();
            }

            if (choice.equals("1")) {
                recordMatch();

            } else if (choice.equals("2")) {
                viewMatchHistory();

            } else if (choice.equals("3")) {

                MatchFileManager fileManager = new MatchFileManager();

                ArrayList<Match> savedMatches = fileManager.loadMatches();

                PerformanceAnalyzer analyzer = new PerformanceAnalyzer();

                analyzer.displayOverallStatistics(savedMatches);

            } else if (choice.equals("4")) {

                MatchFileManager fileManager = new MatchFileManager();

                ArrayList<Match> savedMatches = fileManager.loadMatches();

                PatternAnalyzer analyzer = new PatternAnalyzer();

                analyzer.analyzePatterns(savedMatches);

            } else if (choice.equals("5")) {
                MatchFileManager fileManager = new MatchFileManager();

                ArrayList<Match> savedMatches = fileManager.loadMatches();

                PerformanceReport report = new PerformanceReport();

                report.generateReport(savedMatches);

            } else if (choice.equals("6")) {

                IO.println("Thank you for using Match Pattern Detective!");
                running = false;

            } else {
                IO.println("Invalid choice. Please enter a number from 1 to 6.");
            }
        }
    }

    // Record a new match
    void recordMatch() {

        IO.println("\n==================================");
        IO.println("        RECORD A NEW MATCH");
        IO.println("==================================");

        // Enter match details
        IO.println("Enter opponent name:");
        String opponent = IO.readln().trim();

        while (opponent.isBlank()) {
            IO.println("Invalid name. Please enter an opponent name:");
            opponent = IO.readln().trim();
        }

        // Validate match date
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate matchDate = null;

        IO.println("Enter match date (DD-MM-YYYY):");

        while (matchDate == null) {

            String dateInput = IO.readln();

            try {
                matchDate = LocalDate.parse(dateInput, formatter);

            } catch (DateTimeParseException e) {
                IO.println("Invalid date. Please enter the date in DD-MM-YYYY format:");
            }
        }

        // Validate match outcome
        IO.println("Did you win the match? (yes/no)");
        String result = IO.readln();

        while (!result.equalsIgnoreCase("yes")
                && !result.equalsIgnoreCase("no")) {

            IO.println("Invalid input. Please enter yes or no:");
            result = IO.readln();
        }

        boolean won;

        if (result.equalsIgnoreCase("yes")) {
            won = true;
        } else {
            won = false;
        }

        // Create match
        Match match = new Match(opponent, matchDate, won);
        MatchFileManager fileManager = new MatchFileManager();

        // Validate number of rallies
        IO.println("How many rallies would you like to record?");
        int numberOfRallies = 0;

        while (numberOfRallies <= 0) {

            try {
                numberOfRallies = Integer.parseInt(IO.readln());

                if (numberOfRallies <= 0) {
                    IO.println("Invalid number. Please enter a positive number:");
                }

            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a whole number:");
            }
        }

        // Enter rally details
        for (int i = 1; i <= numberOfRallies; i++) {

            IO.println("\nRally " + i);

            // Validate shot type
            IO.println("Enter shot type (Drive, Drop, Boast, Lob, Volley, Cross-court, Kill):");
            String shotType = IO.readln();

            while (!shotType.equalsIgnoreCase("Drive")
                    && !shotType.equalsIgnoreCase("Drop")
                    && !shotType.equalsIgnoreCase("Boast")
                    && !shotType.equalsIgnoreCase("Lob")
                    && !shotType.equalsIgnoreCase("Volley")
                    && !shotType.equalsIgnoreCase("Cross-court")
                    && !shotType.equalsIgnoreCase("Kill")) {

                IO.println("Invalid shot type. Please enter Drive, Drop, Boast, Lob, Volley, Cross-court, or Kill:");
                shotType = IO.readln();
            }

            shotType = shotType.toLowerCase();

            shotType = shotType.substring(0, 1).toUpperCase()
                    + shotType.substring(1);

            // Validate court area
            IO.println("Enter court area (Front Left, Front Right, Back Left, Back Right):");
            String courtArea = IO.readln();

            while (!courtArea.equalsIgnoreCase("Front Left")
                    && !courtArea.equalsIgnoreCase("Front Right")
                    && !courtArea.equalsIgnoreCase("Back Left")
                    && !courtArea.equalsIgnoreCase("Back Right")) {

                IO.println("Invalid court area. Please enter Front Left, Front Right, Back Left, or Back Right:");
                courtArea = IO.readln();
            }

            String[] areaWords = courtArea.toLowerCase().split(" ");

            courtArea = "";

            for (int j = 0; j < areaWords.length; j++) {

                courtArea += areaWords[j].substring(0, 1).toUpperCase()
                        + areaWords[j].substring(1);

                if (j < areaWords.length - 1) {
                    courtArea += " ";
                }
            }

            // Validate rally outcome
            IO.println("Did you win this rally? (yes/no)");
            String rallyResult = IO.readln();

            while (!rallyResult.equalsIgnoreCase("yes")
                    && !rallyResult.equalsIgnoreCase("no")) {

                IO.println("Invalid input. Please enter yes or no:");
                rallyResult = IO.readln();
            }

            boolean rallyWon;

            if (rallyResult.equalsIgnoreCase("yes")) {
                rallyWon = true;
            } else {
                rallyWon = false;
            }

            // Ask about unforced errors only if the rally was lost
            boolean unforcedError;

            if (rallyWon) {
                unforcedError = false;

            } else {

                IO.println("Was this an unforced error? (yes/no)");
                String errorResult = IO.readln();

                while (!errorResult.equalsIgnoreCase("yes")
                        && !errorResult.equalsIgnoreCase("no")) {

                    IO.println("Invalid input. Please enter yes or no:");
                    errorResult = IO.readln();
                }

                if (errorResult.equalsIgnoreCase("yes")) {
                    unforcedError = true;
                } else {
                    unforcedError = false;
                }
            }

            // Create and add rally
            Rally rally = new Rally(
                    i,
                    shotType,
                    courtArea,
                    rallyWon,
                    unforcedError
            );

            match.addRally(rally);
        }

        // Save match
        fileManager.saveMatch(match);
        IO.println("\nMatch successfully recorded!");

        // Display match summary
        IO.println("\n================================");
        IO.println("         MATCH SUMMARY");
        IO.println("================================");

        IO.println("Opponent: " + match.getOpponent());
        IO.println("Match Date: " + match.getMatchDate().format(formatter));

        if (match.isWon()) {
            IO.println("Match Outcome: Won");
        } else {
            IO.println("Match Outcome: Lost");
        }

        IO.println("Total Rallies Recorded: " + match.getRallies().size());
        IO.println("Rallies Won: " + match.getRalliesWon());
        IO.println("Rallies Lost: " + match.getRalliesLost());
        IO.println("Unforced Errors: " + match.getUnforcedErrors());

        IO.println("Rally Win Percentage: "
                + String.format("%.2f", match.getRallyWinPercentage()) + "%");

        // Display individual rally details
        IO.println("\n================================");
        IO.println("     INDIVIDUAL RALLY DETAILS");
        IO.println("================================");

        for (int i = 0; i < match.getRallies().size(); i++) {

            Rally rally = match.getRallies().get(i);

            IO.println("\nRally Number: " + rally.getRallyNumber());
            IO.println("Shot Type: " + rally.getShotType());
            IO.println("Court Area: " + rally.getCourtArea());

            if (rally.isWon()) {
                IO.println("Rally Outcome: Won");
            } else {
                IO.println("Rally Outcome: Lost");
            }

            if (rally.isUnforcedError()) {
                IO.println("Unforced Error: Yes");
            } else {
                IO.println("Unforced Error: No");
            }
        }

        IO.println("\n================================");
        IO.println("       END OF MATCH REPORT");
        IO.println("================================");
    }

    // Display previously recorded matches
    void viewMatchHistory() {

        MatchFileManager fileManager = new MatchFileManager();

        ArrayList<Match> savedMatches = fileManager.loadMatches();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        IO.println("\n==================================");
        IO.println("           MATCH HISTORY");
        IO.println("==================================");

        if (savedMatches.size() == 0) {

            IO.println("No matches have been recorded yet.");

        } else {

            IO.println("Total Matches Recorded: " + savedMatches.size());

            // Display all saved matches
            for (int i = 0; i < savedMatches.size(); i++) {

                Match match = savedMatches.get(i);

                IO.println("\n----------------------------------");
                IO.println("Match Number: " + (i + 1));
                IO.println("Opponent: " + match.getOpponent());
                IO.println("Date: " + match.getMatchDate().format(formatter));

                if (match.isWon()) {
                    IO.println("Match Outcome: Won");
                } else {
                    IO.println("Match Outcome: Lost");
                }

                IO.println("Total Rallies: " + match.getRallies().size());
                IO.println("Rallies Won: " + match.getRalliesWon());
                IO.println("Rallies Lost: " + match.getRalliesLost());
                IO.println("Unforced Errors: " + match.getUnforcedErrors());

                IO.println("Rally Win Percentage: "
                        + String.format("%.2f",
                        match.getRallyWinPercentage()) + "%");
            }

            // Select a match to view its rallies
            IO.println("\nEnter the match number to view its details.");
            IO.println("Enter 0 to return to the main menu.");

            int selection = -1;

            while (selection < 0 || selection > savedMatches.size()) {

                String input = IO.readln().trim();

                // Ignore empty input
                if (input.isEmpty()) {
                    continue;
                }

                try {

                    selection = Integer.parseInt(input);

                    if (selection < 0 || selection > savedMatches.size()) {
                        IO.println("Invalid selection. Please enter a valid match number:");
                    }

                } catch (NumberFormatException e) {
                    IO.println("Invalid input. Please enter a whole number:");
                }
            }

            if (selection > 0) {

                Match selectedMatch = savedMatches.get(selection - 1);

                displayMatchDetails(selectedMatch, formatter);
            }
        }
        IO.println("\n==================================");
        IO.println("       END OF MATCH HISTORY");
        IO.println("==================================");
    }

    // Display detailed information about a selected match
    void displayMatchDetails(Match match, DateTimeFormatter formatter) {

        IO.println("\n==================================");
        IO.println("        SELECTED MATCH DETAILS");
        IO.println("==================================");

        IO.println("Opponent: " + match.getOpponent());
        IO.println("Date: " + match.getMatchDate().format(formatter));

        if (match.isWon()) {
            IO.println("Match Outcome: Won");
        } else {
            IO.println("Match Outcome: Lost");
        }

        IO.println("\nTotal Rallies: " + match.getRallies().size());
        IO.println("Rallies Won: " + match.getRalliesWon());
        IO.println("Rallies Lost: " + match.getRalliesLost());
        IO.println("Unforced Errors: " + match.getUnforcedErrors());

        IO.println("\n----------------------------------");
        IO.println("       INDIVIDUAL RALLY DETAILS");
        IO.println("----------------------------------");

        for (int i = 0; i < match.getRallies().size(); i++) {

            Rally rally = match.getRallies().get(i);

            IO.println("\nRally Number: " + rally.getRallyNumber());
            IO.println("Shot Type: " + rally.getShotType());
            IO.println("Court Area: " + rally.getCourtArea());

            if (rally.isWon()) {
                IO.println("Rally Outcome: Won");
            } else {
                IO.println("Rally Outcome: Lost");
            }

            if (rally.isUnforcedError()) {
                IO.println("Unforced Error: Yes");
            } else {
                IO.println("Unforced Error: No");
            }
        }

        IO.println("\n==================================");
        IO.println("       END OF MATCH DETAILS");
        IO.println("==================================");
    }
}
