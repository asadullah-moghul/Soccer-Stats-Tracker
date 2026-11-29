import java.util.ArrayList;

public class StatsCalculator {

    // Function to filter matches for a specific player
    public static ArrayList<Match> matchesForPlayer(ArrayList<Match> matches, String playerName) {
        ArrayList<Match> playerMatches = new ArrayList<>();
        for (Match match : matches) {
            if (match.getPlayerName().equalsIgnoreCase(playerName)) {
                playerMatches.add(match);
            }
        }
        return playerMatches;
    }

    // Function to calculate total goals, assists, and minutes played for a list of matches
    public static int totalGoals(ArrayList<Match> matches) {
        int totalGoals = 0;
        for (Match match : matches) {
            totalGoals += match.getGoals();
        }
        return totalGoals;
    }

    // Function to calculate total assists for a list of matches
    public static int totalAssists(ArrayList<Match> matches) {
        int totalAssists = 0;
        for (Match match : matches) {
            totalAssists += match.getAssists();
        }
        return totalAssists;
    }

    // Function to calculate total minutes played for a list of matches
    public static int totalMinutes(ArrayList<Match> matches) {
        int totalMinutes = 0;
        for (Match match : matches) {
            totalMinutes += match.getMinutesPlayed();
        }
        return totalMinutes;
    }

    // Function to calculate per-game averages for goals and assists
    public static double perGame(int total, int matchesPlayed) {
        if (matchesPlayed == 0) {
            return 0.0;
        }
        return (double) total / matchesPlayed;
    }

    // Function to summarize statistics for a specific player
    public static String summarize(String playerName, ArrayList<Match> matches) {
        int matchesPlayed = matches.size();
        int totalGoals = totalGoals(matches);
        int totalAssists = totalAssists(matches);
        int totalMinutes = totalMinutes(matches);

        return String.format(
                "Player: %s\nMatches Played: %d\nTotal Goals: %d\nTotal Assists: %d\nTotal Minutes Played: %d\nGoals per Game: %.2f\nAssists per Game: %.2f",
                playerName,
                matchesPlayed,
                totalGoals,
                totalAssists,
                totalMinutes,
                perGame(totalGoals, matchesPlayed),
                perGame(totalAssists, matchesPlayed)
        );
    }
}