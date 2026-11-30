
import java.util.ArrayList;

public class PerformanceReport {

    // Generate a complete performance report
    public void generateReport(ArrayList<Match> matches) {

        IO.println("\n==========================================");
        IO.println("       MATCH PATTERN DETECTIVE");
        IO.println("          PERFORMANCE REPORT");
        IO.println("==========================================");

        if (matches.size() == 0) {

            IO.println("\nNo saved matches are available.");
            IO.println("Record matches to generate a performance report.");

        } else {

            IO.println("\nTotal Matches Analyzed: " + matches.size());

            // Display overall performance statistics
            PerformanceAnalyzer performanceAnalyzer =
                    new PerformanceAnalyzer();

            performanceAnalyzer.displayOverallStatistics(matches);

            // Display performance pattern analysis
            PatternAnalyzer patternAnalyzer =
                    new PatternAnalyzer();

            patternAnalyzer.analyzePatterns(matches);
        }

        IO.println("\n==========================================");
        IO.println("        END OF PERFORMANCE REPORT");
        IO.println("==========================================");
    }
}
