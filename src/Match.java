import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Match {
    // Fields are final because a logged match is a historical record that shouldn't change after it's created.
    private final LocalDate date;
    private final String playerName;
    private final String opponent;
    private final int minutesPlayed;
    private final int goals;
    private final int assists;
    private static final int CSV_COLUMN_COUNT = 6;

    public Match(LocalDate date, String playerName, String opponent, int minutesPlayed, int goals, int assists) {
        this.date = date;
        this.playerName = playerName;
        this.opponent = opponent;
        this.minutesPlayed = minutesPlayed;
        this.goals = goals;
        this.assists = assists;
    }

    // Parses a CSV line into a Match object to allow loading matches from a file
    public static Match fromCSV(String line) {
        // Passes -1 to split() to include empty strings in the result, so a blank column doesn't get skipped
        String[] parts = line.split(",", -1);
        if (parts.length != CSV_COLUMN_COUNT) {
            throw new IllegalArgumentException("Invalid data format: " + line);
        }

        try {
            LocalDate date = LocalDate.parse(parts[0].trim());
            String playerName = parts[1].trim();
            String opponent = parts[2].trim();
            int minutesPlayed = Integer.parseInt(parts[3].trim());
            int goals = Integer.parseInt(parts[4].trim());
            int assists = Integer.parseInt(parts[5].trim());

            return new Match(date, playerName, opponent, minutesPlayed, goals, assists);
        } catch (DateTimeParseException | NumberFormatException e) {
            throw new IllegalArgumentException("Invalid data format: " + e.getMessage());
        }
    }

    // Converts a Match object into a CSV line to allow saving matches to a file
    public String toCSV() {
        return String.join(",", date.toString(), playerName, opponent, String.valueOf(minutesPlayed), String.valueOf(goals), String.valueOf(assists));
    }

    public LocalDate getDate() {
        return date;
    }

    public String getPlayerName() {
        return playerName;
    }


    public String getOpponent() {
        return opponent;
    }

    public int getMinutesPlayed() {
        return minutesPlayed;
    }

    public int getGoals() {
        return goals;
    }

    public int getAssists() {
        return assists;
    }

    // Called automatically by System.out.println(match), so every place that prints a match uses the same format
    @Override
    public String toString() {
        return date + " - " + playerName + " vs " + opponent + ": " + minutesPlayed + " mins, " + goals + " goals, " + assists + " assists";
    }
}