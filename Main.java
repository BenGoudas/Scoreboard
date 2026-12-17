import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        List<String> teams = Arrays.asList("Red", "Orange", "Yellow", "Green", "Blue", "Indigo", "Violet");
        int[] wins = new int[7];
        int ties = 0;

        File f = new File("Scoreboard.txt");
        Scanner s = new Scanner(f);

        while (s.hasNextLine()) {
            String line = s.nextLine();
            
            Scanner sc = new Scanner(line);
            String team1 = sc.next();
            String team2 = sc.next();

            int score1 = 0;
            int score2 = 0;
            boolean team1Turn = true;

            while (sc.hasNextInt()) {
                int points = sc.nextInt();
                if (points == 0) {
                    team1Turn = !team1Turn;
                } else if (team1Turn) {
                    score1 += points;
                } else {
                    score2 += points;
                }
            }
            sc.close();

            if (score1 > score2) 
            {
                wins[teams.indexOf(team1)]++;
            } 
            else if (score2 > score1) 
            {
                wins[teams.indexOf(team2)]++;
            } 
            else 
            {
                ties++;
            }
        }
        s.close();

        int maxWins = -1;
        String bestTeam = "";
        for (int i = 0; i < teams.size(); i++) {
            if (wins[i] > maxWins) {
                maxWins = wins[i];
                bestTeam = teams.get(i);
            }
        }

        System.out.println("Best Team: " + bestTeam);
        System.out.println("Wins: " + maxWins);
        System.out.println("Ties: " + ties);
    }
}