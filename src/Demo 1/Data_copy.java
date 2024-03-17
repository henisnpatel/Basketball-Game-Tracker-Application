import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: February 29th, 2024
 * Tutorial: 04
 */

public class Data_copy {
    public static void reset() {
        teams.clear();
        teamplayers.clear();
    }

    public static final HashMap<String, HashMap<String, int[]>> teamplayers = new HashMap<>();//This is a hashmap for team players, it's a double hashmap so we can store player names in teams while also storing stats
    public static final HashMap<String, int[]> teams = new HashMap<>();//This is a separate hashmap for team stats, we just store each teams stats in here

    public static boolean storeteamdata(String teamname, int teamties, int teamwins, int teamlosses) {
        if (!teams.containsKey(teamname)) {//This checks if the team name wasn't already previously added to the system
            int[] teamstat = {teamties, teamwins, teamlosses};//this initializes the stats innto the form int[] for the hasmap teams
            teams.put(teamname, teamstat);//this labels the int[] teamstat valuue with the key teamname inside the hashmap
            return true;//since it successfully stored it returns true
        }
        return false;//returns false if an exception was met
    }

    public static boolean DoesTeamNameExist(String teamname) {
        return (teams.containsKey(teamname));//this checks if the hashmap has the key of that name
    }

    public static boolean storeplayerinteam(String teamname, String playername, int playerage, int player2pointers, int player3pointers, int playerfreethrows, int playerballpossesion) {
        HashMap<String, int[]> players = teamplayers.get(teamname);//this is the inner hashmap of teamplayers
        if (players == null) {//if players weren't previously added it makes a new hashmap
            players = new HashMap<>();
        }
        if (DoesPlayerExist(playername)) {//it checks if that team already has the player playername in the system
            return false;
        }
        if (players.containsKey(playername)) {
            return false;
        } else {
            int[] playerstat = {playerage, player2pointers, player3pointers, playerfreethrows, playerballpossesion};//this initializes the int[] inside of the hashmap
            players.put(playername, playerstat);//this puts it inside the innerhashmap
            teamplayers.put(teamname, players);//this puts the inner hashmap inside the overall hashmap with teamname being the key
            return true;//return true
        }
    }

    public static boolean removeplayer(String teamname, String playername) {
        HashMap<String, int[]> newroster = new HashMap<>();//creates a hashmap for the inner hashmap
        newroster = teamplayers.get(teamname);//stores the player hashmap
        if (newroster.containsKey(playername)) {//checks if the playernames exists in the player hashmap from the chosen team
            newroster.remove(playername);//removes that player from that hashmap along with its value
            teamplayers.put(teamname, newroster);//puts the new player hashmap back into the outer hashmap with the removed player
            return true;//returns true if it was successful
        } else {
            return false;//returns false if it was not successful
        }
    }

    public static boolean DoesPlayerExist(String playername) {
        for (String team : teamplayers.keySet()) {//loops through the keys of the outer hashmap
            for (String player : teamplayers.get(team).keySet()) {//loops through the keys of the inner hashmap
                if (player == playername) {//checks if players exists and returns true
                    return true;
                }
            }
        }
        return false;//otherwise false if player does not exist
    }

    public static boolean getteamlist() {
        if (Data.teams.isEmpty()) {
            return true;
        }
        return false;
    }
    /*public static List<Integer> mostscoringplayer(HashMap<String, HashMap<String, int[]>> teamplayers){//all the commmenting for this is the same on menu.java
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
    public static List<Integer> playernearretirement(HashMap<String, HashMap<String, int[]>> teamplayers){//all the commmenting for this is the same on menu.java
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
        for (String teamname : teamplayers.keySet()){
            for (String playername : (teamplayers.get(teamname)).keySet()){
                int[] statlist = (teamplayers.get(teamname)).get(playername);
                int age = statlist[0];
                ArrayList<String> playerList;
                if (ReversePlayerMap.containsKey(age)){
                    playerList = ReversePlayerMap.get(age);
                } else {
                    playerList = new ArrayList<>();
                }
                playerList.add(playername);
                ReversePlayerMap.put(age, playerList);
            }
        }
        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
        sortedKeys.sort(Integer::compareTo);
        return sortedKeys;
    }
    public static List<Integer> mostscoringteams(HashMap<String, HashMap<String, int[]>> teamplayers){//all the commmenting for this is the same on menu.java
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
        for (String teamname : teamplayers.keySet()){
            int points = 0;
            for (String playername : (teamplayers.get(teamname)).keySet()){
                int[] statlist = (teamplayers.get(teamname)).get(playername);
                points += (2 * statlist[1]) + (3 * statlist[2]) + statlist[3];
            }
            ArrayList<String> teamList;
            if (ReversePlayerMap.containsKey(points)){
                teamList = ReversePlayerMap.get(points);
            } else {
                teamList = new ArrayList<>();
            }
            teamList.add(teamname);
            ReversePlayerMap.put(points, teamList);
        }
        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
        sortedKeys.sort(Integer::compareTo);
        return sortedKeys;
    }
    public static List<Double> winratio(HashMap<String, int[]> team){//all the commmenting for this is the same on menu.java
        HashMap<Double, ArrayList<String>> ReverseMap = new HashMap<>();
        double ratio;
        for (String teamnames : teams.keySet()) {
            int[] teamstats = teams.get(teamnames);
            int tie = teamstats[0];
            int win = teamstats[1];
            int loss = teamstats[2];
            if ((tie + win + loss) != 0){
                ratio = (double) win / (tie + win + loss);
            }
            else{
                ratio = 0;
            }
            ArrayList<String> teamsList;
            if (ReverseMap.containsKey(ratio)){
                teamsList = ReverseMap.get(ratio);
            } else {
                teamsList = new ArrayList<>();
            }
            teamsList.add(teamnames);
            ReverseMap.put(ratio, teamsList);
        }
        List<Double> sortedKeys = new ArrayList<>(ReverseMap.keySet());
        sortedKeys.sort(Double::compareTo);
        return sortedKeys;
    }*/
}
