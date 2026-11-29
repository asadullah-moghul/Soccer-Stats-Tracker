import java.util.ArrayList;
import java.io.IOException;

public class Main {
    // Path to the CSV file for storing match data
    private static final String DATA_FILE = "data/matches.csv";

    public static void main(String[] args) {
        // Initialize MatchStorage and load existing matches
        MatchStorage storage = new MatchStorage(DATA_FILE);
        ArrayList<Match> matches;
        try {
            matches = storage.loadMatches();
        } catch (IOException e) {
            System.out.println("Error loading match data: " + e.getMessage());
            return;
        }
        // Start the console menu for user interaction
        ConsoleMenu menu = new ConsoleMenu(storage, matches);
        menu.run();
    }
}