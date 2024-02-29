import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: February 29th, 2024
 * Tutorial: 04
 */

public class Data {

    public static void reset() {
        teams.clear();
        teamplayers.clear();
    }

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

    public static boolean DoesTeamNameExist(String teamname) {
        return (teams.containsKey(teamname));
    }

    public static boolean storeplayerinteam(String teamname, String playername, int playerage, int player2pointers, int player3pointers, int playerfreethrows, int playerballpossesion) {
        HashMap<String, int[]> players = teamplayers.get(teamname);
        if (players == null) {
            players = new HashMap<>();
        }
        if (DoesPlayerExist(playername)) {
            return false;
        }
        if (players.containsKey(playername)) {
            return false;
        } else {
            int[] playerstat = {playerage, player2pointers, player3pointers, playerfreethrows, playerballpossesion};
            players.put(playername, playerstat);
            teamplayers.put(teamname, players);
            return true;
        }
    }

    public static boolean removeplayer(String teamname, String playername) {
        HashMap<String, int[]> newroster = new HashMap<>();
        newroster = teamplayers.get(teamname);
        if (newroster.containsKey(playername)) {
            newroster.remove(playername);
            teamplayers.put(teamname, newroster);
            return true;
        } else {
            return false;
        }
    }

    public static boolean DoesPlayerExist(String playername) {
        for (String team : teamplayers.keySet()) {
            for (String player : teamplayers.get(team).keySet()) {
                if (player == playername) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean getteamlist() {
        if (Data.teams.isEmpty()) {
            return false;
        }
        return true;
    }
    public static List<Integer> mostscoringplayer(HashMap<String, HashMap<String, int[]>> teamplayers){
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
        for (String teamname : teamplayers.keySet()){
            for (String playername : (teamplayers.get(teamname)).keySet()){
                int[] statlist = (teamplayers.get(teamname)).get(playername);
                int points = (2 * statlist[1]) + (3 * statlist[2]) + statlist[3];
                ArrayList<String> playerList;
                if (ReversePlayerMap.containsKey(points)){
                    playerList = ReversePlayerMap.get(points);
                } else {
                    playerList = new ArrayList<>();
                }
                playerList.add(playername);
                ReversePlayerMap.put(points, playerList);
            }
        }
        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
        sortedKeys.sort(Integer::compareTo);
        return sortedKeys;
    }
}

