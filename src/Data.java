import java.util.HashMap;
import java.util.ArrayList;
public class Data {
    public static HashMap<String, ArrayList<String>> teamplayers = new HashMap<>();
    public static HashMap<String, int[]> teams = new HashMap<>();
    public static boolean storeteamdata(String teamname, int teampoints, int teamwins, int teamlosses) {
        if (!teams.containsKey(teamname)) {
            int[] teamstats = {teampoints, teamwins, teamlosses};
            teams.put(teamname, teamstats);
            System.out.println("Stored\n");
            return true;
        }
        return false;
    }
    public static void storeplayerdata(String playername, int playerbirthdate, int playernumber, int playerpoints){
    }
    public static boolean DoesTeamNameExist(String teamname){
        return (teams.containsKey(teamname));
    }
    public static boolean DoesPlayerNameExist(String playername){
        for (ArrayList<String> list : teamplayers.values()) {
            if (list.contains(playername)) {
                return true;
            }
        }
        return false;
    }

}
//HashMap<String, ArrayList<String>> teams = new HashMap<>();
//HashMap<String, String[]> teamstats = new HashMap<>();
