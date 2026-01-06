import java.util.*;

public class IPLScoreAnalysis {

    public static void main(String[] args) {

        // Team -> Players
        HashMap<String, List<String>> teamPlayers = new HashMap<>();

        teamPlayers.put("CSK", Arrays.asList("Dhoni", "Ruturaj"));
        teamPlayers.put("MI", Arrays.asList("Rohit", "Surya"));
        teamPlayers.put("RCB", Arrays.asList("Kohli", "Faf"));

        HashMap<String, List<Integer>> playerScores = new HashMap<>();
        
        playerScores.put("Dhoni", Arrays.asList(40, 35, 20, 30));
        playerScores.put("Ruturaj", Arrays.asList(50, 60, 40, 30));
        playerScores.put("Rohit", Arrays.asList(45, 25, 35, 20));
        playerScores.put("Surya", Arrays.asList(60, 40, 50, 30));
        playerScores.put("Kohli", Arrays.asList(70, 55, 60, 40));
        playerScores.put("Faf", Arrays.asList(30, 45, 35, 25));


        
        HashMap<String, Integer> playerTotal = new HashMap<>();
        for (String player : playerScores.keySet()) {
            int sum = 0;
            for (int score : playerScores.get(player)) {
                sum += score;
            }
            playerTotal.put(player, sum);
        }
        HashMap<String, Integer> teamTotal = new HashMap<>();
        for (String team : teamPlayers.keySet()) {
            int sum = 0;
            for (String player : teamPlayers.get(team)) {
                sum += playerTotal.get(player);
            }
            teamTotal.put(team, sum);
        }
        String bestPlayer = "";
        int maxPlayerScore = 0;
        for (String player : playerTotal.keySet()) {
            if (playerTotal.get(player) > maxPlayerScore) {
                maxPlayerScore = playerTotal.get(player);
                bestPlayer = player;
            }
        }
        String bestTeam = "";
        int maxTeamScore = 0;
        for (String team : teamTotal.keySet()) {
            if (teamTotal.get(team) > maxTeamScore) {
                maxTeamScore = teamTotal.get(team);
                bestTeam = team;
            }
        }
        System.out.println("Highest Scoring Player: " + bestPlayer + " = " + maxPlayerScore);
        System.out.println("Highest Scoring Team: " + bestTeam + " = " + maxTeamScore);
    }
}