import java.util.ArrayList;

public class StatsCalculator {

    public static ArrayList<Match> matchesForPlayer(ArrayList<Match> matches, String playerName) {
        ArrayList<Match> playerMatches = new ArrayList<>();
        for (Match match : matches) {
            // Ignores capitalization because names are typed by hand
            if (match.getPlayerName().equalsIgnoreCase(playerName)) {
                playerMatches.add(match);
            }
        }
        return playerMatches;
    }

    public static int totalGoals(ArrayList<Match> matches) {
        int totalGoals = 0;
        for (Match match : matches) {
            totalGoals += match.getGoals();
        }
        return totalGoals;
    }

    public static int totalAssists(ArrayList<Match> matches) {
        int totalAssists = 0;
        for (Match match : matches) {
            totalAssists += match.getAssists();
        }
        return totalAssists;
    }

    public static int totalMinutes(ArrayList<Match> matches) {
        int totalMinutes = 0;
        for (Match match : matches) {
            totalMinutes += match.getMinutesPlayed();
        }
        return totalMinutes;
    }

    public static double perGame(int total, int matchesPlayed) {
        // Guards against dividing by zero 
        if (matchesPlayed == 0) {
            return 0.0;
        }
        // Casts to double to avoid integer division, which would round down
        return (double) total / matchesPlayed;
    }

    // Calculates the longest streak of matches with at least one goal scored, assuming the matches are in chronological order
    public static int longestScoringStreak(ArrayList<Match> matches) {
        int longestStreak = 0;
        int currentStreak = 0;

        for (Match match : matches) {
            if (match.getGoals() > 0) {
                currentStreak++;
                if (currentStreak > longestStreak) {
                    longestStreak = currentStreak;
                }
            } else {
                currentStreak = 0;
            }
        }
        return longestStreak;
    }

    public static String summarize(String playerName, ArrayList<Match> matches) {
        int matchesPlayed = matches.size();
        int totalGoals = totalGoals(matches);
        int totalAssists = totalAssists(matches);
        int totalMinutes = totalMinutes(matches);

        return String.format(
                "Player: %s\nMatches Played: %d\nTotal Goals: %d\nTotal Assists: %d\nTotal Minutes Played: %d\nGoals per Game: %.2f\nAssists per Game: %.2f\nLongest Scoring Streak: %d",
                playerName,
                matchesPlayed,
                totalGoals,
                totalAssists,
                totalMinutes,
                perGame(totalGoals, matchesPlayed),
                perGame(totalAssists, matchesPlayed),
                longestScoringStreak(matches)
        );
    }
}