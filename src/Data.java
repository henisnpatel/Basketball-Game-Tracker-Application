import java.util.HashMap;
import java.util.ArrayList;
public class Data {
    HashMap<String, ArrayList<String>> ams = new HashMap<>();
    HashMap<String, String[]> teamstats = new HashMap<>();
    String[] statsArray = new String[3];
    statsArray[0] = "Win";
    statsArray[1] = "Loss";
    statsArray[2] = "Draw";
    teamstats.put("TeamName", statsArray);
    public static void storeteamdata(String teamname, int teampoints, int teamwins, int teamlosses){
    }
    public static void storeplayerdata(String playername, int playerbirthdate, int playernumber, int playerpoints){
    }

}
//HashMap<String, ArrayList<String>> teams = new HashMap<>();
//HashMap<String, String[]> teamstats = new HashMap<>();
