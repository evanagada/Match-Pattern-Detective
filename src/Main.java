
import java.time.LocalDate;

public class Main {

    void main() {

        IO.println("==================================");
        IO.println("     MATCH PATTERN DETECTIVE");
        IO.println("==================================");

        // Enter match details
        IO.println("Enter opponent name:");
        String opponent = IO.readln();

        IO.println("Enter match date (DD-MM-YYYY):");
        LocalDate matchDate = LocalDate.parse(IO.readln());

        IO.println("Did you win the match? (yes/no)");
        String result = IO.readln();

        boolean won;

        if (result.equalsIgnoreCase("yes")) {
            won = true;
        } else {
            won = false;
        }

        // Create match
        Match match = new Match(opponent, matchDate, won);

        IO.println("\nMatch successfully recorded!");

        // Enter rally details
        IO.println("How many rallies would you like to record?");
        int numberOfRallies = Integer.parseInt(IO.readln());

        for (int i = 1; i <= numberOfRallies; i++) {

            IO.println("\nRally " + i);

            IO.println("Enter shot type:");
            String shotType = IO.readln();

            IO.println("Enter court area:");
            String courtArea = IO.readln();

            IO.println("Did you win this rally? (yes/no)");
            String rallyResult = IO.readln();

            boolean rallyWon;

            if (rallyResult.equalsIgnoreCase("yes")) {
                rallyWon = true;
            } else {
                rallyWon = false;
            }

            IO.println("Was this an unforced error? (yes/no)");
            String errorResult = IO.readln();

            boolean unforcedError;

            if (errorResult.equalsIgnoreCase("yes")) {
                unforcedError = true;
            } else {
                unforcedError = false;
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

        // Display match summary
        IO.println("\n================================");
        IO.println("         MATCH SUMMARY");
        IO.println("================================");

        IO.println("Opponent: " + match.getOpponent());
        IO.println("Match Date: " + match.getMatchDate());

        if (match.isWon()) {
            IO.println("Match Outcome: Won");
        } else {
            IO.println("Match Outcome: Lost");
        }

        IO.println("Total Rallies Recorded: " + match.getRallies().size());

        IO.println("================================");
    }
}
