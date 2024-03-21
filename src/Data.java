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

    public final HashMap<String, HashMap<String, Player>> teamplayers;
    public final HashMap<String, Team> teams;

    public Data(){
        teamplayers = new HashMap<>();
        teams = new HashMap<>();
    }


    public HashMap<String, Team> getallteams(){
        return teams;
    }

    public HashMap<String, HashMap<String, Player>> getteamplayers(){
        return teamplayers;
    }

    public int getallplayers(){
        int totalplayers = 0;
        for(HashMap<String, Player> team : teamplayers.values()){
            totalplayers += team.size();
        }
        return totalplayers;
    }

    public boolean isteamsempty() {
        return teams.isEmpty();
    }

    public boolean storeteamdata(String teamname, int teamties, int teamwins, int teamlosses) {
        if (!DoesTeamNameExist(teamname)) {
            Team team = new Team(teamname, teamties, teamwins, teamlosses);
            teams.put(teamname, team);
            return true;
        }
        return false;
    }

    public  boolean DoesTeamNameExist(String teamname) {
        return (teams.containsKey(teamname));
    }

    public  boolean storeplayerinteam(String teamname, String playername, int playerage, int player2pointers, int player3pointers, int playerfreethrows) {
        HashMap<String, Player> players = teamplayers.get(teamname);
        if (players == null) {
            players = new HashMap<>();
            teamplayers.put(teamname,players);
        }
        if (DoesPlayerExist(playername)) {
            return false;
        } else {
            Player player = new Player(teamname, playername, playerage, player2pointers, player3pointers, playerfreethrows);
            players.put(playername, player);
            teamplayers.put(teamname, players);
            Team team = teams.get(teamname);
            team.addPlayer(player);
            return true;
        }
    }

    public  boolean DoesPlayerExist(String playername) {
        for (String team : teamplayers.keySet()) {
            for (String player : teamplayers.get(team).keySet()) {
                if (player.equals(playername)) {
                    return true;
                }
            }
        }
        return false;
    }

    public  boolean removeplayer(String teamname, String playername) {
        if (teamplayers.containsKey(teamname)) {
            HashMap<String, Player> newroster = teamplayers.get(teamname);
            if (newroster.containsKey(playername)) {
                newroster.remove(playername);
                teamplayers.put(teamname, newroster);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public  ArrayList<ArrayList<Object>> getteamlist(){
        ArrayList<ArrayList<Object>> listitem = new ArrayList<>();
        for(String name: teams.keySet()) {
            Team team = teams.get(name);
            ArrayList<Object> values = new ArrayList<>();
            values.add(team.getTeamName());
            values.add(team.getTeamWins());
            values.add(team.getTeamLosses());
            values.add((team.getTeamTies()));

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
                listitem.add(player.getPlayerName());
                listitem.add(player.getPlayerAge());
                listitem.add(player.getPlayerTwoPointers());
                listitem.add(player.getPlayerThreePointers());
                listitem.add(player.getPlayerFreeThrows());

                teamplayerlist.add(listitem);
            }
        }
        return teamplayerlist;
    }


    public  ArrayList<ArrayList<Object>> getwinpercentlist(){
        HashMap<Double, ArrayList<String>> ReverseMap = new HashMap<>();
        for (Team team : teams.values() ) {
            double winpercentage = team.calculateWinPercentage();
            ArrayList<String> teamsList;
            if (ReverseMap.containsKey(winpercentage)){
                teamsList = ReverseMap.get(winpercentage);
            } else {
                teamsList = new ArrayList<>();
            }
            teamsList.add(team.getTeamName());
            ReverseMap.put(winpercentage, teamsList);
        }

        List<Double> sortedKeys = new ArrayList<>(ReverseMap.keySet());
        sortedKeys.sort(Double::compareTo);

        ArrayList<ArrayList<Object>> winpercentlist = new ArrayList<>();
        for (int rank = (sortedKeys.size()); rank > 0; rank--){
            Double doublenum = sortedKeys.get(rank - 1);
            for (String teamname : ReverseMap.get(doublenum)){
                Team team = teams.get(teamname);
                int totalgames = team.getTeamTies() + team.getTeamWins() + team.getTeamLosses();

                ArrayList<Object> listitem = new ArrayList<>();
                listitem.add((sortedKeys.size()+1 - rank));
                listitem.add(team);
                listitem.add(team.getTeamWins());
                listitem.add(totalgames);
                listitem.add(doublenum);

                winpercentlist.add(listitem);
            }
        }
        return winpercentlist;
    }


    public  ArrayList<ArrayList<Object>> gethighestscoringteam(){
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
        for (Team team : teams.values()) {
            HashMap<String, Player> players = teamplayers.get(team.getTeamName());
            for(int i =0; i<players.size(); i++){

            }
            int points = team.calculateTotalPoints(team.getTeamName());

            ArrayList<String> teamList;
            if (ReversePlayerMap.containsKey(points)) {
                teamList = ReversePlayerMap.get(points);
            } else {
                teamList = new ArrayList<>();
            }
            teamList.add(team.getTeamName());
            ReversePlayerMap.put(points, teamList);
        }

        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
        sortedKeys.sort(Integer::compareTo);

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
                playerList.add(player.getPlayerName());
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

    public  ArrayList<ArrayList<Object>> getplayeragecategory(){
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();

        for (HashMap<String, Player> playerMap : teamplayers.values()) {
            for (Player player : playerMap.values()) {
                int age = player.getPlayerAge();
                ArrayList<String> playerList;
                if (ReversePlayerMap.containsKey(age)){
                    playerList = ReversePlayerMap.get(age);
                } else {
                    playerList = new ArrayList<>();
                }
                playerList.add(player.getPlayerName());
                ReversePlayerMap.put(age, playerList);
            }
        }
        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
        sortedKeys.sort(Integer::compareTo);

        ArrayList<ArrayList<Object>> playeragecategorylist = new ArrayList<>();

        for (int rank = (sortedKeys.size()); rank > 0; rank--){
            Integer age = sortedKeys.get(rank - 1);
            for (String playername : ReversePlayerMap.get(age)){

                ArrayList<Object> listitem = new ArrayList<>();
                listitem.add((sortedKeys.size()+1) - rank);
                listitem.add(playername);
                listitem.add(age);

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

