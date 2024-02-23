import java.util.HashMap;
import java.util.ArrayList;
import java.util.Set;

public class Data {
    public static final HashMap<String, ArrayList<String>> teamplayers = new HashMap<>();
    public static final HashMap<String, int[]> teams = new HashMap<>();
    public static ArrayList<String> roster = new ArrayList<>();

    public static boolean storeteamdata(String teamname, int teampoints, int teamwins, int teamlosses) {
        if (!teams.containsKey(teamname)) {
            int[] teamstat = {teampoints, teamwins, teamlosses};
            teams.put(teamname, teamstat);
            teams.put()
            return true;
        }
        return false;
    }
    public static boolean storeplayerinteam(String teamname, String playername) {
        if (!teamplayers.containsValue(playername)){
            roster.add(playername);
            teamplayers.put(teamname, roster);
            return true;
        }
        return false;
    }
    public static boolean storeplayerdata(String playername, int playerage, int playerpoints, int player3pointers, int playerfreethrows, int playerballpossesion){
        return true;
    }
    public static boolean DoesTeamNameExist(String teamname){
        return (teams.containsKey(teamname));
    }
    public static boolean DoesTeamHavePlayers(String teamname){
        return (teamplayers.containsKey(teamname));
    }
    public static void PrintTeamPlayers(String teamname){
        ArrayList<String> List = Data.teamplayers.get(teamname);
        System.out.println("The names of the players on this team are:");
        for (int x = 0; x < List.size(); x++){
            System.out.println("--" + List.get(x));
        }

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

