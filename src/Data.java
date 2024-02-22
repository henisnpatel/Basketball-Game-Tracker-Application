import java.util.HashMap;
import java.util.ArrayList;
public class Data {
    public static HashMap<String, ArrayList<String>> ams = new HashMap<>();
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

}
//HashMap<String, ArrayList<String>> teams = new HashMap<>();
//HashMap<String, String[]> teamstats = new HashMap<>();
