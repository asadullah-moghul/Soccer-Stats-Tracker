import java.util.ArrayList;
import java.io.IOException;

public class Main {
    // Saved the file path as a constant so it can be changed in one place instead of multiple places in the code.
    private static final String DATA_FILE = "data/matches.csv";

    public static void main(String[] args) {
        MatchStorage storage = new MatchStorage(DATA_FILE);
        ArrayList<Match> matches;
        try {
            matches = storage.loadMatches();
        } catch (IOException e) {
            System.out.println("Error loading match data: " + e.getMessage());
            // Exited the program if the data file can't be read, as continuing would overwrite the file and lose all data
            return;
        }
        ConsoleMenu menu = new ConsoleMenu(storage, matches);
        menu.run();
    }
}