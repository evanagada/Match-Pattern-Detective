
import java.util.ArrayList;

public class PatternAnalyzer {

    // Analyze performance patterns across all saved matches
    public void analyzePatterns(ArrayList<Match> matches) {

        IO.println("\n==================================");
        IO.println("       PERFORMANCE ANALYSIS");
        IO.println("==================================");

        if (matches.size() == 0) {

            IO.println("No saved matches are available.");
            IO.println("Record some matches to analyze your performance.");

        } else {

            String[] shotTypes = {
                    "Drive", "Drop", "Boast", "Lob",
                    "Volley", "Cross-court", "Kill"
            };

            String[] courtAreas = {
                    "Front Left", "Front Right",
                    "Back Left", "Back Right"
            };

            int[] shotTotals = new int[shotTypes.length];
            int[] shotLosses = new int[shotTypes.length];
            int[] shotErrors = new int[shotTypes.length];

            int[] areaTotals = new int[courtAreas.length];
            int[] areaLosses = new int[courtAreas.length];
            int[] areaErrors = new int[courtAreas.length];

            int totalLostRallies = 0;
            int totalUnforcedErrors = 0;

            // Analyze every rally from every saved match
            for (int i = 0; i < matches.size(); i++) {

                Match match = matches.get(i);

                for (int j = 0; j < match.getRallies().size(); j++) {

                    Rally rally = match.getRallies().get(j);

                    // Analyze shot types
                    for (int k = 0; k < shotTypes.length; k++) {

                        if (rally.getShotType().equalsIgnoreCase(shotTypes[k])) {

                            shotTotals[k]++;

                            if (!rally.isWon()) {
                                shotLosses[k]++;
                                totalLostRallies++;
                            }

                            if (rally.isUnforcedError()) {
                                shotErrors[k]++;
                                totalUnforcedErrors++;
                            }
                        }
                    }

                    // Analyze court areas
                    for (int k = 0; k < courtAreas.length; k++) {

                        if (rally.getCourtArea().equalsIgnoreCase(courtAreas[k])) {

                            areaTotals[k]++;

                            if (!rally.isWon()) {
                                areaLosses[k]++;
                            }

                            if (rally.isUnforcedError()) {
                                areaErrors[k]++;
                            }
                        }
                    }
                }
            }

            // Display shot type analysis
            IO.println("\n---------- SHOT TYPE ANALYSIS ----------");

            double highestShotLossPercentage = 0;
            String weakestShot = "None";

            int highestShotErrors = 0;
            String shotWithMostErrors = "None";

            for (int i = 0; i < shotTypes.length; i++) {

                double lossPercentage = 0;

                if (shotTotals[i] > 0) {
                    lossPercentage =
                            (double) shotLosses[i] / shotTotals[i] * 100;
                }

                IO.println("\n" + shotTypes[i]);
                IO.println("Total Rallies: " + shotTotals[i]);
                IO.println("Lost Rallies: " + shotLosses[i]);
                IO.println("Rally Loss Percentage: "
                        + String.format("%.2f", lossPercentage) + "%");
                IO.println("Unforced Errors: " + shotErrors[i]);

                if (shotTotals[i] > 0
                        && lossPercentage > highestShotLossPercentage) {

                    highestShotLossPercentage = lossPercentage;
                    weakestShot = shotTypes[i];
                }

                if (shotErrors[i] > highestShotErrors) {
                    highestShotErrors = shotErrors[i];
                    shotWithMostErrors = shotTypes[i];
                }
            }

            // Display court area analysis
            IO.println("\n---------- COURT AREA ANALYSIS ----------");

            double highestAreaLossPercentage = 0;
            String weakestArea = "None";

            int highestAreaErrors = 0;
            String areaWithMostErrors = "None";

            for (int i = 0; i < courtAreas.length; i++) {

                double lossPercentage = 0;

                if (areaTotals[i] > 0) {
                    lossPercentage =
                            (double) areaLosses[i] / areaTotals[i] * 100;
                }

                IO.println("\n" + courtAreas[i]);
                IO.println("Total Rallies: " + areaTotals[i]);
                IO.println("Lost Rallies: " + areaLosses[i]);
                IO.println("Rally Loss Percentage: "
                        + String.format("%.2f", lossPercentage) + "%");
                IO.println("Unforced Errors: " + areaErrors[i]);

                if (areaTotals[i] > 0
                        && lossPercentage > highestAreaLossPercentage) {

                    highestAreaLossPercentage = lossPercentage;
                    weakestArea = courtAreas[i];
                }

                if (areaErrors[i] > highestAreaErrors) {
                    highestAreaErrors = areaErrors[i];
                    areaWithMostErrors = courtAreas[i];
                }
            }

            // Display performance insights
            IO.println("\n---------- PERFORMANCE INSIGHTS ----------");

            IO.println("Total Lost Rallies: " + totalLostRallies);
            IO.println("Total Unforced Errors: " + totalUnforcedErrors);

            if (totalLostRallies > 0) {

                IO.println("Shot Type with Highest Rally Loss Percentage: "
                        + weakestShot + " ("
                        + String.format("%.2f", highestShotLossPercentage)
                        + "%)");

                IO.println("Court Area with Highest Rally Loss Percentage: "
                        + weakestArea + " ("
                        + String.format("%.2f", highestAreaLossPercentage)
                        + "%)");

            } else {
                IO.println("No lost rallies were recorded.");
            }

            if (totalUnforcedErrors > 0) {

                IO.println("Shot Type with Most Unforced Errors: "
                        + shotWithMostErrors + " ("
                        + highestShotErrors + ")");

                IO.println("Court Area with Most Unforced Errors: "
                        + areaWithMostErrors + " ("
                        + highestAreaErrors + ")");

            } else {
                IO.println("No unforced errors were recorded.");
            }
        }

        IO.println("\n==================================");
        IO.println("       END OF ANALYSIS");
        IO.println("==================================");
    }
}
