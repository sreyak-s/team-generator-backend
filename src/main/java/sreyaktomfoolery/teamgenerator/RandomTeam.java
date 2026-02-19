package sreyaktomfoolery.teamgenerator;

import java.util.*;

public class RandomTeam {

    private String players[];
    private int size;
    private String team1[];
    private String team2[];
    private int chosen[];
    private Random random;

    public RandomTeam(List<String> playerList) {

        this.size = playerList.size();

        if (size % 2 != 0) {
            throw new IllegalArgumentException("Number of players must be even");
        }

        players = playerList.toArray(new String[0]);
        team1 = new String[size / 2];
        team2 = new String[size / 2];
        chosen = new int[size];
        random = new Random();
    }

    public int randomIndex() {
        return random.nextInt(players.length);
    }

    public boolean isTaken(int num) {
        for (int i = 0; i < size; i++) {
            if (chosen[i] == num) {
                return true;
            }
        }
        return false;
    }

    public Map<String, List<String>> createTeam() {

        int lastcalled = -1;
        int lastcalled1 = -1;
        int lastcalled2 = -1;

        Arrays.fill(chosen, -1);

        while (lastcalled < size - 1) {

            if (lastcalled1 < size / 2 - 1) {
                int randomindex = randomIndex();
                if (!isTaken(randomindex)) {
                    lastcalled1++;
                    team1[lastcalled1] = players[randomindex];
                    lastcalled++;
                    chosen[lastcalled] = randomindex;
                }
            }

            if (lastcalled2 < size / 2 - 1) {
                int randomindex = randomIndex();
                if (!isTaken(randomindex)) {
                    lastcalled2++;
                    team2[lastcalled2] = players[randomindex];
                    lastcalled++;
                    chosen[lastcalled] = randomindex;
                }
            }
        }

        Map<String, List<String>> teams = new HashMap<>();
        teams.put("team1", Arrays.asList(team1));
        teams.put("team2", Arrays.asList(team2));

        return teams;
    }
}
