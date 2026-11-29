import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleMenu {
    // Menu options
    private static final int LOG_MATCH = 1;
    private static final int VIEW_MATCHES = 2;
    private static final int VIEW_PLAYER_STATS = 3;
    private static final int EXIT = 4;

    private final Scanner scanner = new Scanner(System.in);
    private final MatchStorage storage;
    private final ArrayList<Match> matches;

    public ConsoleMenu(MatchStorage storage, ArrayList<Match> matches) {
        this.storage = storage;
        this.matches = matches;
    }

    // Run the console menu
    public void run() {
        boolean running = true;
        while (running) {
            // Display menu options
            System.out.println("Soccer Stats Tracker Menu:");
            System.out.println(LOG_MATCH + ". Log a new match");
            System.out.println(VIEW_MATCHES + ". View all matches");
            System.out.println(VIEW_PLAYER_STATS + ". View player statistics");
            System.out.println(EXIT + ". Exit");
            System.out.print("Choose an option: ");

            // Read user input and handle menu options
            int choice = readInt("Choose an option: ", LOG_MATCH, EXIT);

            switch (choice) {
                case LOG_MATCH:
                    logMatch();
                    break;
                case VIEW_MATCHES:
                    showAllMatches();
                    break;
                case VIEW_PLAYER_STATS:
                    showPlayerStats();
                    break;
                case EXIT:
                    System.out.println("Exiting...");
                    running = false;
                    break;
            }
        }
    }

    // Function to log a new match
    public void logMatch() {
        try {
            System.out.print("Enter match date (YYYY-MM-DD): ");
            String dateInput = scanner.nextLine();
            LocalDate date = LocalDate.parse(dateInput);

            String playerName = readName("Enter player name: ");

            String opponent = readName("Enter opponent: ");

            int minutesPlayed = readInt("Enter minutes played: ", 0, 120);

            int goals = readInt("Enter goals scored: ", 0, 120);

            int assists = readInt("Enter assists made: ", 0, 120);

            Match match = new Match(date, playerName, opponent, minutesPlayed, goals, assists);
            matches.add(match);
            storage.saveMatches(matches);
            System.out.println("Match logged successfully.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        } catch (IOException e) {
            System.out.println("Error saving match data: " + e.getMessage());
        }
    }

    // Function to display all logged matches
    public void showAllMatches() {
        if (matches.isEmpty()) {
            System.out.println("No matches logged yet.");
        } else {
            System.out.println("Logged Matches:");
            for (Match match : matches) {
                System.out.println(match);
            }
        }
    }

    // Function to display statistics for a specific player
    public void showPlayerStats() {
        String playerName = readName("Enter player name to view statistics: ");
        ArrayList<Match> playerMatches = StatsCalculator.matchesForPlayer(matches, playerName);
        if (playerMatches.isEmpty()) {
            System.out.println("No matches found for player: " + playerName);
        } else {
            String summary = StatsCalculator.summarize(playerName, playerMatches);
            System.out.println(summary);
        }
    }

    // Helper function to read an integer input within a specified range
    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    // Helper function to read a non-empty name input that doesn't contain commas
    private String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty() && !input.contains(",")) {
                return input;
            }
            System.out.println("Please enter a name that isn't blank and doesn't contain commas.");
        }
    }
}