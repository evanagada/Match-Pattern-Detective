
import java.util.ArrayList;

public class PerformanceAnalyzer {

    // Calculate and display overall performance statistics
    public void displayOverallStatistics(ArrayList<Match> matches) {

        IO.println("\n==================================");
        IO.println("      OVERALL PERFORMANCE");
        IO.println("           STATISTICS");
        IO.println("==================================");

        if (matches.size() == 0) {

            IO.println("No saved matches are available.");
            IO.println("Record some matches to view your statistics.");

        } else {

            int totalMatches = matches.size();
            int matchesWon = 0;
            int matchesLost = 0;

            int totalRallies = 0;
            int totalRalliesWon = 0;
            int totalRalliesLost = 0;
            int totalUnforcedErrors = 0;

            // Calculate statistics across all matches
            for (int i = 0; i < matches.size(); i++) {

                Match match = matches.get(i);

                if (match.isWon()) {
                    matchesWon++;
                } else {
                    matchesLost++;
                }

                totalRallies += match.getRallies().size();
                totalRalliesWon += match.getRalliesWon();
                totalRalliesLost += match.getRalliesLost();
                totalUnforcedErrors += match.getUnforcedErrors();
            }

            // Calculate percentages
            double matchWinPercentage =
                    (double) matchesWon / totalMatches * 100;

            double rallyWinPercentage = 0;

            if (totalRallies > 0) {
                rallyWinPercentage =
                        (double) totalRalliesWon / totalRallies * 100;
            }

            double averageUnforcedErrors =
                    (double) totalUnforcedErrors / totalMatches;

            // Display match statistics
            IO.println("\n---------- MATCH STATISTICS ----------");

            IO.println("Total Matches Played: " + totalMatches);
            IO.println("Matches Won: " + matchesWon);
            IO.println("Matches Lost: " + matchesLost);

            IO.println("Match Win Percentage: "
                    + String.format("%.2f", matchWinPercentage) + "%");

            // Display rally statistics
            IO.println("\n---------- RALLY STATISTICS ----------");

            IO.println("Total Rallies Played: " + totalRallies);
            IO.println("Total Rallies Won: " + totalRalliesWon);
            IO.println("Total Rallies Lost: " + totalRalliesLost);

            IO.println("Rally Win Percentage: "
                    + String.format("%.2f", rallyWinPercentage) + "%");

            // Display error statistics
            IO.println("\n---------- ERROR STATISTICS ----------");

            IO.println("Total Unforced Errors: " + totalUnforcedErrors);

            IO.println("Average Unforced Errors Per Match: "
                    + String.format("%.2f", averageUnforcedErrors));
        }

        IO.println("\n==================================");
        IO.println("      END OF STATISTICS");
        IO.println("==================================");
    }
}
