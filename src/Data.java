import java.util.Collections;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: April 11, 2024
 * Tutorial: 04
 */

public class Data {

    /**
     * Resets the league data by clearing the teams and teamplayers hashmaps.
     */

    public void reset(){
        teamplayers.clear();
        teams.clear();
    }

    public final HashMap<String, HashMap<String, Player>> teamplayers;//was made public because it is accessed in other .class files
    public final HashMap<String, Team> teams;//same with this one

    /**
     * Constructor for new Data object which initializes the teamplayers and teams HashMaps.
     */

    public Data(){
        teamplayers = new HashMap<>();//this is the basis of the data class
        teams = new HashMap<>();//initializing
    }

    /**
     * Retrieves all teams in the league.
     * @return HashMap of all the teams.
     */

    public HashMap<String, Team> getallteams(){
        return teams;//returns the team hashmap
    }

    /**
     * Retrieves all players grouped into their teams.
     * @return A HashMap of players grouped by team.
     */

    public HashMap<String, HashMap<String, Player>> getteamplayers(){
        return teamplayers;//returns the player hashmap
    }

    /**
     * Checks if the league has any teams stored.
     * @return true if there are no teams in teams Hashmap, otherwise false.
     */

    public boolean isteamsempty() {
        return teams.isEmpty();//checks if its empty
    }

    /**
     * Stores a new team in the league only if the team name does not already exist, otherwise nothing is stored.
     * @param teamname Name of the team.
     * @param teamties Number of ties for the team.
     * @param teamwins Number of wins for the team.
     * @param teamlosses Number of losses for the team.
     * @return true if the team was successfully added teams hashmap, otherwise false.
     */

    public boolean storeteamdata(String teamname, int teamties, int teamwins, int teamlosses) {
        if (!DoesTeamNameExist(teamname)) {//if the team does not already exist
            Team team = new Team(teamname, teamties, teamwins, teamlosses);//it creates a new team object
            teams.put(teamname, team);//and stores it in team
            return true;//if its successful it returns true
        }
        return false;//if its unsuccessful return false
    }

    /**
     * Checks if a team exists in the league.
     * @param teamname The name of the team to check.
     * @return true if the team exists in teams hashmap, otherwise false.
     */

    public  boolean DoesTeamNameExist(String teamname) {
        return (teams.containsKey(teamname));//checks in the hashmap if the teamname exists
    }

    /**
     * Stores a player under a specific team only if the team exists and the player doesn't already exist in that team, otherwise nothing
     * is stored.
     * @param teamname The name of the team.
     * @param playername The name of the player.
     * @param playerage The age of the player.
     * @param player2pointers The number of 2-pointers scored by the player.
     * @param player3pointers The number of 3-pointers scored by the player.
     * @param playerfreethrows The number of free throws scored by the player.
     * @return true if the player was successfully added, otherwise false.
     */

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

    /**
     * Checks if a player exists in any team within the league.
     * @param playername The name of the player to check.
     * @return true if the player exists under any team in teamplayers hashmap, false otherwise.
     */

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

    /**
     * Removes a player from a specific team. If the team or player does not exist, then nothing is executed.
     * @param teamname The name of the team.
     * @param playername The name of the player to be removed.
     * @return true if the player was successfully removed from teamplayers hashmap, otherwise false.
     */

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

    /**
     * Retrieves list of teams along with their respective stats.
     * This method iterates over the (@code teams) hashmap, getting team name,
     * ties, wins, and losses, and compiles this information into an ArrayList.
     *
     * @return An ArrayList containing ArrayLists of Objects with team statistics.
     */

    public  ArrayList<ArrayList<Object>> getteamlist(){
        ArrayList<ArrayList<Object>> listitem = new ArrayList<>();//initializes it
        for(String name: teams.keySet()) {//for all teams in the teams hashmap
            Team team = teams.get(name);//grabs the teams object
            ArrayList<Object> values = new ArrayList<>();//initializes
            values.add(team.getName());//these are for the headers that are used later in menu
            values.add((team.getTeamTies()));//same for this
            values.add(team.getTeamWins());//same for this as well
            values.add(team.getTeamLosses());// and same for this

            listitem.add(values);//added to the overall array
        }
        return listitem;//return this array
    }

    /**
     * Retrieves a list of all players from a specific team along with their statistics.
     * @param teamname The name of the team.
     * @return An ArrayList containing ArrayLists of Objects with player statistics for the specified team.
     */

    public  ArrayList<ArrayList<Object>> getplayerlist(String teamname){
        HashMap<String, Player> playerlist = teamplayers.get(teamname);//initializing the player list
        ArrayList<ArrayList<Object>> teamplayerlist = new ArrayList<>();//intiazling the team player list
        if (DoesTeamNameExist(teamname) && playerlist!=null && !playerlist.isEmpty()) {//checks if the team exists and if it has players
            for (String playername : playerlist.keySet()) {//checks for all the players in the team
                Player player = playerlist.get(playername);//grabs the objects
                ArrayList<Object> listitem = new ArrayList<>();//creates a dummy array list
                listitem.add(player.getPlayerTeamName());//adds all of these valyes to it
                listitem.add(player.getName());
                listitem.add(player.getPlayerAge());
                listitem.add(player.getPlayerTwoPointers());
                listitem.add(player.getPlayerThreePointers());
                listitem.add(player.getPlayerFreeThrows());

                teamplayerlist.add(listitem);//adds it to the overall team player list that was initialized earlier
            }
        }
        return teamplayerlist;//returns the array list
    }

    /**
     * Calculates and returns a list of teams sorted based off their win percentage in ascending order.
     * @return An ArrayList containing ArrayLists of Objects with team names, win counts, total games, and win percentages.
     */

    public ArrayList<ArrayList<Object>> getwinpercentlist() {
        List<Team> sortedTeams = new ArrayList<>(teams.values());//initializes it
        sortedTeams.sort(Team::compareTo);//this sorts the teams ascending order

        ArrayList<ArrayList<Object>> winpercentlist = new ArrayList<>();//initializing
        int rank = 1;//rank alway going to start at one
        for (int i = sortedTeams.size() - 1; i >= 0; i--) {//since its ascending and we need the highest value we check the end of the list first
            Team team = sortedTeams.get(i);//grabs the objects from the sorted list
            double winPercentage = team.calculateWinPercentage();//set as a double
            int totalGames = team.getTeamTies() + team.getTeamWins() + team.getTeamLosses();//total games is just the number of ties, wins, and losses combined

            ArrayList<Object> listitem = new ArrayList<>();//dummy array list
            listitem.add(rank++);//stores all of these vslus in the dummy list
            listitem.add(team.getName());
            listitem.add(team.getTeamWins());
            listitem.add(totalGames);
            listitem.add(winPercentage);

            winpercentlist.add(listitem);//adds it to the overall arraylist that was initialized earlier
        }
        return winpercentlist;//returns the array list
    }

    /**
     * Gets total points of each of teams and returns a list of the teams
     * sorted based of their total points in ascending order
     *
     * @return An ArrayList containing ArrayLists of Objects with the rank, team name, and total points scored.
     */

    public  ArrayList<ArrayList<Object>> gethighestscoringteam(){
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();//initializes the hashmap
        for (Team team : teams.values()) {//for every team
            int points = team.calculateTotalPoints();//uses a function from team class to combine all the team's player's points

            ArrayList<String> teamList;//also intializing
            if (ReversePlayerMap.containsKey(points)) {//if the map contains the points (some team already has the same amount of points)
                teamList = ReversePlayerMap.get(points);//grab the existing list
            } else {
                teamList = new ArrayList<>();//else make a new one
            }
            teamList.add(team.getName());//add the adjusted or new list back to the map
            ReversePlayerMap.put(points, teamList);
        }

        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());//creates another list of sorted keys
        Collections.sort(sortedKeys, new TeampointsComparator());//uses collections to sort it and implements the comparator

        ArrayList<ArrayList<Object>> highestscoringteamlist = new ArrayList<>();//initalizes a new list

        for (int rank = (sortedKeys.size()); rank > 0; rank--) {//it checks for ranks in sorted keys (starts at the end and goes down
            Integer totalpoints = sortedKeys.get(rank - 1);//use rank - 1 because it woul be out of index if not
            for (String teamname : ReversePlayerMap.get(totalpoints)) {//for all the teamnames in the reverse hashmap

                ArrayList<Object> listitem = new ArrayList<>();//
                listitem.add((sortedKeys.size() + 1) - rank);
                listitem.add(teamname);
                listitem.add(totalpoints);

                highestscoringteamlist.add(listitem);
            }
        }
        return highestscoringteamlist;
    }

    /**
     * Retrieves a list of players sorted by their scoring points in descending order.
     * This method iterates through all players in all teams, calculates their total scoring points,
     * and ranks them from the highest scorer to the lowest. Each player's name along with their total
     * points and rank is then compiled into an ArrayList. The method handles players with the same
     * scoring points by grouping them under the same rank.
     *
     * @return (@code ArrayList<ArrayList<Object>>) where each inner ArrayList contains the rank of
     *         the player's name, and their total points. The list is ordered from the highest scoring player to the lowest.
     */

    public  ArrayList<ArrayList<Object>> getmostscoringplayers(){
        HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>(); // Map to store players against their total points for reverse lookup
        // Iterate through all teams and their players to calculate and map points to players
        for (HashMap<String, Player> playerMap : teamplayers.values()){
            for (Player player : playerMap.values()){
                int points = player.calculatePlayerPoints(); // Calculate player points
                // Retrieve or initialize the player list associated with the points
                ArrayList<String> playerList;
                if (ReversePlayerMap.containsKey(points)){
                    playerList = ReversePlayerMap.get(points);
                } else {
                    playerList = new ArrayList<>();
                }
                playerList.add(player.getName()); // Add player name to the list
                ReversePlayerMap.put(points, playerList); // Map points to updated player list
            }
        }
        // Sort the keys (points) in ascending order for ranking
        List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
        sortedKeys.sort(Integer::compareTo);// Prepare the final list for output

        ArrayList<ArrayList<Object>> mostscoringplayerlist = new ArrayList<>();

        for (int rank = (sortedKeys.size()); rank > 0; rank--){ //Iterate through sorted keys in reverse to rank players from highest to lowest points
            Integer totalpoints = sortedKeys.get(rank - 1); // Get total points
            for (String player : ReversePlayerMap.get(totalpoints)){ // Iterate through players with those points

                ArrayList<Object> listitem = new ArrayList<>(); // Prepare list item
                listitem.add((sortedKeys.size()+1) - rank); // Calculate and add rank
                listitem.add(player); // Add player name
                listitem.add(totalpoints); // Add total points

                mostscoringplayerlist.add(listitem); // Add to the final list
            }
        }

        return mostscoringplayerlist; // Return the ranked list of players
    }

    /**
     * Groups players by their age and sorts them into a list based off their ages in ascending order .
     * @return An ArrayList containing ArrayLists of Objects with the player's rank, name, and age.
     */
    public ArrayList<ArrayList<Object>> getplayeragecategory() {
        HashMap<Integer, ArrayList<Player>> playerAgeMap = new HashMap<>(); //create map to group players by age
        // for loops Populate the playerAgeMap
        for (HashMap<String, Player> playerMap : teamplayers.values()) {
            for (Player player : playerMap.values()) {
                int age = player.getPlayerAge();//stores current players age
                if (!playerAgeMap.containsKey(age)) {//checks if playerAgeMap hashmap does not already contain age group
                    playerAgeMap.put(age, new ArrayList<>());//adds a new age group to playerAgeMap
                }
                playerAgeMap.get(age).add(player);//put player in the playerAgeMap Hashmap with age as their key
            }
        }

        // Sort the players by age using Comparable (Player class implements Comparable)
        List<Integer> sortedAges = new ArrayList<>(playerAgeMap.keySet());
        Collections.sort(sortedAges);

        // Construct the result list
        ArrayList<ArrayList<Object>> playeragecategorylist = new ArrayList<>();
        int rank = 1; //initializing rank starting at 1
        // Loop through each age group, ordered from youngest to oldest.
        for (int age : sortedAges) {
            ArrayList<Player> players = playerAgeMap.get(age); //getting list of players for current age group
            //Looping through players in age group and adding their details
            for (Player player : players) {
                ArrayList<Object> listitem = new ArrayList<>(); //created new list for details of the players
                listitem.add(rank++); //adding rank and incrementing rank by 1 for next player
                listitem.add(player.getName()); //adding player's name
                listitem.add(player.getPlayerAge()); //adding player's age
                playeragecategorylist.add(listitem); //adding the list with players details list to overall statistics list
            }
        }
        return playeragecategorylist; //return ordered 2D list of players with their details in the inner lists in ascending order based off age
    }

    /**
     * Calculates and returns summary of key stats across entire league.
     * This method aggregates data from all teams and players within league, getting totals for
     * number of teams, players, wins, losses, ties, and points scored.
     *
     * @return (@code ArrayList<Object>) containing total number of teams, players, wins,
     *         losses, ties, and points scored across the league
     *         - The total number of teams (Integer)
     *         - The total number of players (Integer)
     *         - The total number of wins (Integer)
     *         - The total number of losses (Integer)
     *         - The total number of ties (Integer)
     *         - The total number of points scored by all players (Integer)
     */

    public  ArrayList<Object> getsumofallstatsoftheleague(){
        int points = 0; // Total points scored by all players
        int numofteams = teams.size(); // Total number of teams
        int numofplayers = 0; // Total number of players
        int numofwins = 0; // Total wins across all teams
        int numofties = 0; // Total ties across all teams
        int numofloss = 0; // Total losses across all teams
        for (Team team : teams.values()){ // Iterate through all teams to get their wins, ties, and losses
            numofwins += team.getTeamWins();
            numofties += team.getTeamTies();
            numofloss += team.getTeamLosses();
        }
        for (HashMap<String, Player> playerMap : teamplayers.values()) {// Iterate through all players to count players and get points
            numofplayers += playerMap.size();
            for (Player player : playerMap.values()) {
                points += player.calculatePlayerPoints();
            }
        }

        ArrayList<Object> leaguesummary = new ArrayList<>(); // Compile the league summary stats into an ArrayList
        leaguesummary.add(numofteams);
        leaguesummary.add(numofplayers);
        leaguesummary.add(numofwins);
        leaguesummary.add(numofloss);
        leaguesummary.add(numofties);
        leaguesummary.add(points);

        return leaguesummary;// Return the league summary statistics
    }
}

