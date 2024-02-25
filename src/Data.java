import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;
public class Data {
    public static final HashMap<String, HashSet<String>> teamplayers = new HashMap<>();
    public static final HashMap<String, int[]> teams = new HashMap<>();
    public static final HashMap<String, int[]> players = new HashMap<>();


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
    public static boolean storeplayerinteam(String teamname, String playername) {
        HashSet<String> teamroster = teamplayers.get(teamname);
        if (teamroster == null) {
            teamroster = new HashSet<>();
        }
        if (teamroster.add(playername)){
            teamplayers.put(teamname, teamroster);
            return true;
        }
        return false;
    }
    public static boolean storeplayerdata(String playername, int playerage, int playerpoints, int player3pointers, int playerfreethrows, int playerballpossesion){
        int[] playerstat = {playerage, playerpoints, player3pointers, playerfreethrows, playerballpossesion};
        players.put(playername, playerstat);
        return true;
    }
    public static boolean DoesTeamHavePlayers(String teamname){
        return teamplayers.containsKey(teamname);
    }


    /*public static boolean DoesPlayerNameExist(String playername) {
        for (ArrayList<String> list : teamplayers.values()) {
            if (list.contains(playername)) {
                return true;
            }
        }
        return false;
    }*/
}

