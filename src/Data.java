import java.util.Collections;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */

public class Data {

    public void reset(){
        teamplayers.clear();
        teams.clear();
    }

    public final HashMap<String, HashMap<String, Player>> teamplayers;//was made public because it is accessed in other .class files
    public final HashMap<String, Team> teams;//same with this one

    public Data(){
        teamplayers = new HashMap<>();//this is the basis of the data class
        teams = new HashMap<>();//initializing
    }


    public HashMap<String, Team> getallteams(){
        return teams;//returns the team hashmap
    }

    public HashMap<String, HashMap<String, Player>> getteamplayers(){
        return teamplayers;//returns the player hashmap
    }

    public boolean isteamsempty() {
        return teams.isEmpty();//checks if its empty
    }

    public boolean storeteamdata(String teamname, int teamties, int teamwins, int teamlosses) {
        if (!DoesTeamNameExist(teamname)) {//if the team does not already exist
            Team team = new Team(teamname, teamties, teamwins, teamlosses);//it creates a new team object
            teams.put(teamname, team);//and stores it in team
            return true;//if its successful it returns true
        }
        return false;//if its unsuccessful return false
    }

    public  boolean DoesTeamNameExist(String teamname) {
        return (teams.containsKey(teamname));//checks in the hashmap if the teamname exists
    }

    public  boolean storeplayerinteam(String teamname, String playername, int playerage, int player2pointers, int player3pointers, int playerfreethrows) {
        HashMap<String, Player> players = teamplayers.get(teamname);//initialize
        if(!DoesTeamNameExist(teamname)){//checks if the team hasn't already been added
            return false;//if teamname doesn't exist that means player is in a non-existent team
        }
        if (players == null) {//checks if player doesn't exist
            players = new HashMap<>();//initializing hashmap
            teamplayers.put(teamname,players);//puts the objects into the hashmap
        }
        if (DoesPlayerExist(playername)) {//if player exists this checks for duplicates
            return false;
        } else {
            Player player = new Player(teamname, playername, playerage, player2pointers, player3pointers, playerfreethrows);//creates new object
            players.put(playername, player);//puts the player into the player hashmap
            teamplayers.put(teamname, players);//puts it into the overall teamplayers hashmap
            Team team = teams.get(teamname);//grabs the team object
            team.addPlayer(player);//adds the player to the tea,
            return true;//returns true if successful
        }
    }

    public  boolean DoesPlayerExist(String playername) {
        for (String team : teamplayers.keySet()) {//for all teams
            for (String player : teamplayers.get(team).keySet()) {//for all players in that team
                if (player.equals(playername)) {//if player object is tthe same as this name
                    return true;//returns true if it exists
                }
            }
        }
        return false;//returns false if it does not exist
    }

    public  boolean removeplayer(String teamname, String playername) {
        if (teamplayers.containsKey(teamname)) {//if teamplayers has such team
            HashMap<String, Player> newroster = teamplayers.get(teamname);//initializing the hashmap
            if (newroster.containsKey(playername)) {//if the team contains the player
                newroster.remove(playername);//removes the player
                teamplayers.put(teamname, newroster);//puts the new roster back into teams
                return true;//returns true if successful
            } else {
                return false;//returns false if player or team does not exist
            }
        }
        return false;
    }

    public  ArrayList<ArrayList<Object>> getteamlist(){
        ArrayList<ArrayList<Object>> listitem = new ArrayList<>();//initializes it
        for(String name: teams.keySet()) {//for all teams in the teams hashmap
            Team team = teams.get(name);//teams
            ArrayList<Object> values = new ArrayList<>();
            values.add(team.getName());
            values.add((team.getTeamTies()));
            values.add(team.getTeamWins());
            values.add(team.getTeamLosses());

            listitem.add(values);
        }
        return listitem;
    }

    public  ArrayList<ArrayList<Object>> getplayerlist(String teamname){
        HashMap<String, Player> playerlist = teamplayers.get(teamname);
        ArrayList<ArrayList<Object>> teamplayerlist = new ArrayList<>();
        if (DoesTeamNameExist(teamname) && playerlist!=null && !playerlist.isEmpty()) {
            for (String playername : playerlist.keySet()) {
                Player player = playerlist.get(playername);
                ArrayList<Object> listitem = new ArrayList<>();
                listitem.add(player.getPlayerTeamName());
                listitem.add(player.getName());
                listitem.add(player.getPlayerAge());
                listitem.add(player.getPlayerTwoPointers());
                listitem.add(player.getPlayerThreePointers());
                listitem.add(player.getPlayerFreeThrows());

                teamplayerlist.add(listitem);
            }
        }
        return teamplayerlist;
    }


    public ArrayList<ArrayList<Object>> getwinpercentlist() {
        List<Team> sortedTeams = new ArrayList<>(teams.values());
        sortedTeams.sort(Team::compareTo);

        ArrayList<ArrayList<Object>> winpercentlist = new ArrayList<>();
        int rank = 1;
        for (int i = sortedTeams.size() - 1; i >= 0; i--) {
            Team team = sortedTeams.get(i);
            double winPercentage = team.calculateWinPercentage();
            int totalGames = team.getTeamTies() + team.getTeamWins() + team.getTeamLosses();

            ArrayList<Object> listitem = new ArrayList<>();
            listitem.add(rank++);
            listitem.add(team.getName());
            listitem.add(team.getTeamWins());
            listitem.add(totalGames);
            listitem.add(winPercentage);

            winpercentlist.add(listitem);
        }
        return winpercentlist;
    }


    public  ArrayList<ArrayList<Object>> gethighestscoringteam(){
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
        for (Team team : teams.values()) {
            int points = team.calculateTotalPoints();

            ArrayList<String> teamList;
            if (ReversePlayerMap.containsKey(points)) {
                teamList = ReversePlayerMap.get(points);
            } else {
                teamList = new ArrayList<>();
            }
            teamList.add(team.getName());
            ReversePlayerMap.put(points, teamList);
        }

        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
        Collections.sort(sortedKeys, new TeampointsComparator());

        ArrayList<ArrayList<Object>> highestscoringteamlist = new ArrayList<>();

        for (int rank = (sortedKeys.size()); rank > 0; rank--) {
            Integer totalpoints = sortedKeys.get(rank - 1);
            for (String teamname : ReversePlayerMap.get(totalpoints)) {

                ArrayList<Object> listitem = new ArrayList<>();
                listitem.add((sortedKeys.size() + 1) - rank);
                listitem.add(teamname);
                listitem.add(totalpoints);

                highestscoringteamlist.add(listitem);
            }
        }
        return highestscoringteamlist;
    }


    public  ArrayList<ArrayList<Object>> getmostscoringplayers(){
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
        for (HashMap<String, Player> playerMap : teamplayers.values()){
            for (Player player : playerMap.values()){
                int points = player.calculatePlayerPoints();

                ArrayList<String> playerList;
                if (ReversePlayerMap.containsKey(points)){
                    playerList = ReversePlayerMap.get(points);
                } else {
                    playerList = new ArrayList<>();
                }
                playerList.add(player.getName());
                ReversePlayerMap.put(points, playerList);
            }
        }

        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
        sortedKeys.sort(Integer::compareTo);

        ArrayList<ArrayList<Object>> mostscoringplayerlist = new ArrayList<>();

        for (int rank = (sortedKeys.size()); rank > 0; rank--){
            Integer totalpoints = sortedKeys.get(rank - 1);
            for (String player : ReversePlayerMap.get(totalpoints)){

                ArrayList<Object> listitem = new ArrayList<>();
                listitem.add((sortedKeys.size()+1) - rank);
                listitem.add(player);
                listitem.add(totalpoints);

                mostscoringplayerlist.add(listitem);
            }
        }

        return mostscoringplayerlist;
    }

    public ArrayList<ArrayList<Object>> getplayeragecategory() {
        HashMap<Integer, ArrayList<Player>> playerAgeMap = new HashMap<>();

        // Populate the playerAgeMap
        for (HashMap<String, Player> playerMap : teamplayers.values()) {
            for (Player player : playerMap.values()) {
                int age = player.getPlayerAge();
                if (!playerAgeMap.containsKey(age)) {
                    playerAgeMap.put(age, new ArrayList<>());
                }
                playerAgeMap.get(age).add(player);
            }
        }

        // Sort the players by age using Comparable (Player class implements Comparable)
        List<Integer> sortedAges = new ArrayList<>(playerAgeMap.keySet());
        Collections.sort(sortedAges);

        // Construct the result list
        ArrayList<ArrayList<Object>> playeragecategorylist = new ArrayList<>();
        int rank = 1;
        for (int age : sortedAges) {
            ArrayList<Player> players = playerAgeMap.get(age);
            for (Player player : players) {
                ArrayList<Object> listitem = new ArrayList<>();
                listitem.add(rank++);
                listitem.add(player.getName());
                listitem.add(player.getPlayerAge());
                playeragecategorylist.add(listitem);
            }
        }
        return playeragecategorylist;
    }

    public  ArrayList<Object> getsumofallstatsoftheleague(){
        int points = 0;
        int numofteams = teams.size();
        int numofplayers = 0;
        int numofwins = 0;
        int numofties = 0;
        int numofloss = 0;
        for (Team team : teams.values()){
            numofwins += team.getTeamWins();
            numofties += team.getTeamTies();
            numofloss += team.getTeamLosses();
        }
        for (HashMap<String, Player> playerMap : teamplayers.values()) {
            numofplayers += playerMap.size();
            for (Player player : playerMap.values()) {
                points += player.calculatePlayerPoints();
            }
        }

        ArrayList<Object> leaguesummary = new ArrayList<>();
        leaguesummary.add(numofteams);
        leaguesummary.add(numofplayers);
        leaguesummary.add(numofwins);
        leaguesummary.add(numofloss);
        leaguesummary.add(numofties);
        leaguesummary.add(points);

        return leaguesummary;
    }

}

