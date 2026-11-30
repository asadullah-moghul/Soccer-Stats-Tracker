# Soccer Stats Tracker

A Java command-line tool for logging soccer players' match performances and viewing season stats.

## The Problem

I play indoor soccer on a weekly basis with a group of 10 - 15 friends. Currently, we don't keep track of any player or game stats. So, it's difficult to look back at previous games, evaluate player performances, or compare players' stats.

## How It Works

When the program starts, it loads every saved match from `data/matches.csv`. Each row is one player's performance in one game: the date, player, opponent, minutes played, goals, assists, and longest scoring streak. A menu then lets the user:

1. **Log a new match.** Each input is checked before it's accepted, and the match is saved to the CSV right away so nothing is lost if the program is closed.
2. **View all matches** that have been logged.
3. **View a player's stats**: matches played; total goals, assists, and minutes; goals and assists per game; and their longest scoring streak (most consecutive matches with at least one goal).

![System Diagram](docs/system-diagram.png)

The code is split into one class per job:

| File | Responsibility |
|---|---|
| `src/Main.java` | Entry point: loads the saved data and starts the menu |
| `src/ConsoleMenu.java` | Menu loop and validated user input |
| `src/Match.java` | One player's match, and converting it to/from a CSV row |
| `src/MatchStorage.java` | Reading and writing `data/matches.csv` |
| `src/StatsCalculator.java` | Totals, per-game averages, and longest scoring streak for a player |

## Tech Stack

- **Language:** Java 17+
- **Standard libraries:** `java.io` (BufferedReader, BufferedWriter, FileReader, FileWriter), `java.time` (LocalDate), `java.util` (ArrayList, Scanner)
- **Data storage:** CSV file (`data/matches.csv`)
- **Tools:** Git/GitHub, VS Code, draw.io (system diagram)

## Setup

1. Install the **Java Development Kit (JDK) 17 or newer**.
2. Clone the repository and move into it:
   ```
   git clone https://github.com/asadullah-moghul/Soccer-Stats-Tracker.git
   cd Soccer-Stats-Tracker
   ```
3. Compile and run. Run these **from the repository root**.
   ```
   javac -d out src/*.java
   java -cp out Main
   ```

The repository includes sample data in `data/matches.csv`, so stats are available right away. If that file is deleted, the program starts with no matches and creates the file again when the first match is logged.

## Example Run

Logging a match, mistyping a menu option, then viewing that player's updated stats (user input shown after each prompt):

```
Soccer Stats Tracker Menu:
1. Log a new match
2. View all matches
3. View player statistics
4. Exit
Choose an option: 1
Enter match date (YYYY-MM-DD): 2026-10-16
Enter player name: Sam Ortiz
Enter opponent: Hillcrest SC
Enter minutes played: 90
Enter goals scored: 2
Enter assists made: 1
Match logged successfully.
Soccer Stats Tracker Menu:
1. Log a new match
2. View all matches
3. View player statistics
4. Exit
Choose an option: abc
Invalid input. Please enter a valid integer.
Please enter a number between 1 and 4.
Choose an option: 3
Enter player name to view statistics: sam ortiz
Player: sam ortiz
Matches Played: 5
Total Goals: 3
Total Assists: 4
Total Minutes Played: 375
Goals per Game: 0.60
Assists per Game: 0.80
Longest Scoring Streak: 1
Longest Scoring Streak: 1
Soccer Stats Tracker Menu:
1. Log a new match
2. View all matches
3. View player statistics
4. Exit
Choose an option: 4
Exiting...
```

Invalid input (letters instead of numbers, negative numbers, blank names, or names containing commas) is rejected with a message and asked for again instead of crashing the program.

## Roadmap

- [x] Load saved matches from CSV
- [x] Log matches through the terminal
- [x] Save matches to CSV
- [x] View past matches and player stats
- [x] Calculate totals and averages
- [x] Validate input and handle edge cases (invalid numbers, blank names, commas in names, missing data file)
- [x] Calculate longest scoring streak (Schedule)
- [ ] JUnit tests for edge cases (Schedule)
- [ ] Data visualizations (Schedule)
- [ ] GUI instead of the terminal (Schedule)

## Demo

https://youtu.be/_9DZMH3EC0U
