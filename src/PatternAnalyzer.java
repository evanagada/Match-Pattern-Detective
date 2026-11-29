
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

            int[] shotLosses = new int[shotTypes.length];
            int[] shotErrors = new int[shotTypes.length];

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

            int highestShotLosses = 0;
            String weakestShot = "None";

            for (int i = 0; i < shotTypes.length; i++) {

                IO.println(shotTypes[i] + " - Lost Rallies: "
                        + shotLosses[i]
                        + ", Unforced Errors: " + shotErrors[i]);

                if (shotLosses[i] > highestShotLosses) {
                    highestShotLosses = shotLosses[i];
                    weakestShot = shotTypes[i];
                }
            }

            // Display court area analysis
            IO.println("\n---------- COURT AREA ANALYSIS ----------");

            int highestAreaLosses = 0;
            String weakestArea = "None";

            for (int i = 0; i < courtAreas.length; i++) {

                IO.println(courtAreas[i] + " - Lost Rallies: "
                        + areaLosses[i]
                        + ", Unforced Errors: " + areaErrors[i]);

                if (areaLosses[i] > highestAreaLosses) {
                    highestAreaLosses = areaLosses[i];
                    weakestArea = courtAreas[i];
                }
            }

            // Display performance insights
            IO.println("\n---------- PERFORMANCE INSIGHTS ----------");

            IO.println("Total Lost Rallies: " + totalLostRallies);
            IO.println("Total Unforced Errors: " + totalUnforcedErrors);

            if (totalLostRallies > 0) {
                IO.println("Shot Type with Most Lost Rallies: "
                        + weakestShot + " (" + highestShotLosses + ")");
                IO.println("Court Area with Most Lost Rallies: "
                        + weakestArea + " (" + highestAreaLosses + ")");
            } else {
                IO.println("No lost rallies were recorded.");
            }

            if (totalUnforcedErrors > 0) {
                IO.println("Unforced errors were recorded across "
                        + "different shot types and court areas.");
            } else {
                IO.println("No unforced errors were recorded.");
            }
        }

        IO.println("\n==================================");
        IO.println("       END OF ANALYSIS");
        IO.println("==================================");
    }
}

