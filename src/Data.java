import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: February 29th, 2024
 * Tutorial: 04
 */

public class Data {
    public static final HashMap<String, HashMap<String, int[]>> teamplayers = new HashMap<>();
    public static final HashMap<String, int[]> teams = new HashMap<>();

    public static boolean storeteamdata(String teamname, int teampoints, int teamwins, int teamlosses) {
        if (!teams.containsKey(teamname)) {
            int[] teamstat = {teampoints, teamwins, teamlosses};
            teams.put(teamname, teamstat);
            return true;
        }
        return false;
    }
    public static boolean DoesTeamNameExist(String teamname){
        return (teams.containsKey(teamname));
    }
    public static boolean storeplayerinteam(String teamname, String playername, int playerage, int playerpoints, int player3pointers, int playerfreethrows, int playerballpossesion) {
        HashMap<String, int[]> players = teamplayers.get(teamname);
        if (players == null) {
            players = new HashMap<>();
        }
        if (players.containsKey(playername)) {
            return false;
        } else {
            int[] playerstat = {playerage, playerpoints, player3pointers, playerfreethrows, playerballpossesion};
            players.put(playername, playerstat);
            teamplayers.put(teamname, players);
            return true;
        }
    }
}

