import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleMenu {
    // Created variables for menu option to improve readability
    private static final int LOG_MATCH = 1;
    private static final int VIEW_MATCHES = 2;
    private static final int VIEW_PLAYER_STATS = 3;
    private static final int EXIT = 4;

    // Created a Scanner instance to read user input from the console
    private final Scanner scanner = new Scanner(System.in);
    private final MatchStorage storage;
    private final ArrayList<Match> matches;

    // Added a constructor to initialize the MatchStorage and matches list
    public ConsoleMenu(MatchStorage storage, ArrayList<Match> matches) {
        this.storage = storage;
        this.matches = matches;
    }

    // Wrote a run method to display the menu and handle user input until the user chooses to exit
    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("Soccer Stats Tracker Menu:");
            System.out.println(LOG_MATCH + ". Log a new match");
            System.out.println(VIEW_MATCHES + ". View all matches");
            System.out.println(VIEW_PLAYER_STATS + ". View player statistics");
            System.out.println(EXIT + ". Exit");

            // Used a readInt method to handle user input and validate it as an integer within a specified range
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

    // Added a method to log a new match, which prompts the user for match details
    public void logMatch() {
        try {
            // Prompted the user for date first to ensure match date is valid before asking for other details
            System.out.print("Enter match date (YYYY-MM-DD): ");
            String dateInput = scanner.nextLine();
            LocalDate date = LocalDate.parse(dateInput);

            String playerName = readName("Enter player name: ");

            String opponent = readName("Enter opponent: ");

            // Made sure to validate that minutes played isn't negative or greater than 120, as a soccer match is typically 90 minutes long with possible extra time
            int minutesPlayed = readInt("Enter minutes played: ", 0, 120);

            int goals = readInt("Enter goals scored: ", 0, 100);

            int assists = readInt("Enter assists made: ", 0, 100);

            Match match = new Match(date, playerName, opponent, minutesPlayed, goals, assists);
            matches.add(match);
            // Saved the matches right away instead of on exit, so closing the terminal can't lose a logged match
            storage.saveMatches(matches);
            System.out.println("Match logged successfully.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        } catch (IOException e) {
            System.out.println("Error saving match data: " + e.getMessage());
        }
    }

    // Added a method to display all logged matches, which iterates through the matches list and prints each match's details
    public void showAllMatches() {
        // Handled the case where there are no matches logged yet, so the user isn't confused by an empty list
        if (matches.isEmpty()) {
            System.out.println("No matches logged yet.");
        } else {
            System.out.println("Logged Matches:");
            for (Match match : matches) {
                System.out.println(match);
            }
        }
    }

    // Added a method to display player statistics, which prompts the user for a player name and calculates their stats using the StatsCalculator class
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

    // Added a method to read an integer from the user instead of using scanner.nextInt() for better input validation
    private int readInt(String prompt, int min, int max) {
        // Loops until the user enters a valid integer within the specified range so the program doesn't crash or behave unexpectedly on bad input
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

    // Added a method to read a name from the user, which ensures the name isn't blank or contains commas, as those would break the CSV format
    private String readName(String prompt) {
        // Loops until the user enters a valid name so the program doesn't save invalid data to the CSV file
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