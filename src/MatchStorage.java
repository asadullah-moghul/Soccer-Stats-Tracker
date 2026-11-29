import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class MatchStorage {
    private final File csvFile;
    private static final String CSV_HEADER = "date,player name,opponent,minutes played,goals,assists";

    public MatchStorage(String csvPath) {
        this.csvFile = new File(csvPath);
    }

    public ArrayList<Match> loadMatches() throws IOException {
        ArrayList<Match> matches = new ArrayList<>();

        // Returns an empty list instead of throwing an exception if the file doesn't exist, so the program can start with no matches logged yet
        if (!csvFile.exists()) {
            return matches;
        }


        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            br.readLine(); 
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; 
                }
                try {
                    Match match = Match.fromCSV(line);
                    matches.add(match);
                } catch (IllegalArgumentException e) {
                    // Skips invalid lines instead of crashing the program, so one bad row doesn't prevent loading the rest of the file
                    System.err.println("Skipping invalid line: " + line);
                }
            }
        }
        return matches;
    }

    // Saves the matches to the CSV file, overwriting any existing data so the file always reflects the current state of the matches list
    public void saveMatches(ArrayList<Match> matches) throws IOException {
        // Recreates the data/ folder if it was deleted, so saving doesn't fail.
        File parentDir = csvFile.getParentFile();
        if (parentDir != null) {
            parentDir.mkdirs();
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile))) {
            bw.write(CSV_HEADER);
            bw.newLine();
            for (Match match : matches) {
                bw.write(match.toCSV());
                bw.newLine();
            }
        }
    }
}