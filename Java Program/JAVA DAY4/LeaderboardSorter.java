import java.util.*;

public class LeaderboardSorter {

    public static void rankPlayers(String[] players, int[] scores) {

        Integer[] index = new Integer[players.length];

        for (int i = 0; i < players.length; i++)
            index[i] = i;

        Arrays.sort(index, (a, b) -> {
            if (scores[b] != scores[a])
                return Integer.compare(scores[b], scores[a]);

            return players[a].compareToIgnoreCase(players[b]);
        });

        System.out.println("Leaderboard:");

        for (int i : index) {
            System.out.println(players[i] + " - " + scores[i]);
        }
    }

    public static void main(String[] args) {

        String[] players = {"John", "alex", "Bob", "ALICE"};
        int[] scores = {90, 95, 90, 95};

        rankPlayers(players, scores);
    }
}