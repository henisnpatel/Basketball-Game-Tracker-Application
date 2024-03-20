/*
import java.core.util.HashMap;
import java.core.util.Scanner;
import java.core.util.ArrayList;
import java.core.util.List;


*/
/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: February 29th, 2024
 * Tutorial: 04
 *//*

public class Menu_copy {
    private static final Scanner scanner = new Scanner(System.in);
    private static final String PLAYER_FORMAT = "%-14s\t%-3s\t%-6s\t%-9s\t%-10s\t%-8s";
    private static final String PLAYER_HEADER = String.format(PLAYER_FORMAT, "Playername", "Age", "Points", "3Pointers", "Freethrows", "Ballposs");
    private static String PLAYER_SEP = "";
    static {
        for (int i = 0; i<PLAYER_HEADER.length(); i++){
            PLAYER_SEP += "-";
        }
    }
    private static final String TEAM_FORMAT = "%-10s\t%-4s\t%-4s\t%-6s";
    private static final String HEADER = String.format(TEAM_FORMAT, "core.objects.Team", "Ties", "Wins", "Losses");
    private static String TEAM_SEP = "";
    static {
        for (int i = 0; i<HEADER.length(); i++){
            TEAM_SEP += "-";
        }
    }

    private static final String TEAMSTATS_FORMAT = "%-4s\t%-10s\t%-6s\t%-4s\t%-6s";
    private static final String HEADERSTATS = String.format(TEAMSTATS_FORMAT, "Ranking", "core.objects.Team", "Wins", "Games", "Ratio");
    private static String TEAM_SEPERATE = "";
    static {
        for (int i = 0; i<HEADERSTATS.length(); i++){
            TEAM_SEPERATE += "-";
        }
    }

    private static final String PLAYERPOINTFORMAT = "%-6s\t%-10s\t%-6s";
    private static final String HEADERPOINT = String.format(PLAYERPOINTFORMAT, "Ranking", "core.objects.Player", "Points");
    private static String POINT_SEPERATE = "";
    static {
        for (int i = 0; i<HEADERPOINT.length(); i++){
            POINT_SEPERATE += "-";
        }
    }
    private static final String AGEFORMAT = "%-6s\t%-10s\t%-6s";
    private static final String HEADERAGE = String.format(AGEFORMAT, "Ranking", "core.objects.Player", "Age");
    private static String AGE_SEPERATE = "";
    static {
        for (int i = 0; i<HEADERAGE.length(); i++){
            AGE_SEPERATE += "-";
        }
    }
    private static final String TEAMPOINTFORMAT = "%-6s\t%-10s\t%-6s";
    private static final String HEADERTEAMPOINT= String.format(TEAMPOINTFORMAT, "Ranking", "core.objects.Team", "Points");
    private static String TEAMPOINT_SEPERATE = "";
    static {
        for (int i = 0; i<HEADERTEAMPOINT.length(); i++){
            TEAMPOINT_SEPERATE += "-";
        }
    }
    private static final String LEAGUEFORMAT = "%-15s\t%-15s\t%-15s\t%-15s\t%-15s\t%-15s";
    private static final String LEAGUEPOINT= String.format(LEAGUEFORMAT, "Total-Teams", "Total-Players","Total-Wins", "Total-Losses", "Total-Ties", "Total-Points");
    private static String LEAGUE_SEPERATE = "";
    static {
        for (int i = 0; i<LEAGUEPOINT.length(); i++){
            LEAGUE_SEPERATE += "-";
        }
    }


    private static final ArrayList<String> menuoptions = new ArrayList<>();

    static {
        menuoptions.add("Exit");
        menuoptions.add("Add a basketball team");
        menuoptions.add("Add a player for the team roster");
        menuoptions.add("Remove a player from a team");
        menuoptions.add("View list of the teams");
        menuoptions.add("View list of the players in a team");
        menuoptions.add("Whats the ranking of the teams based on win percentage");
        menuoptions.add("View the team with the most scoring players");
        menuoptions.add("Whats the ranking of the most scoring players");
        menuoptions.add("See the ranking of all players according to their age");
        menuoptions.add("View the sum of all the stats of the league");
    }

    public static void displaymenu() {
        System.out.println("\nBasketball core.objects.Team Roster management menu:\n");
        for (int i = 0; i < menuoptions.size(); i++) {
            System.out.println("\t" + (i) + ". " + menuoptions.get(i));
        }
        String option = scanner.nextLine();
        int choice = Integer.parseInt(option);
        while (choice != 0) {
            if (choice > 0 && choice < menuoptions.size()) {
                System.out.printf("Selected option %d. %s%n", choice, menuoptions.get(choice));
                System.out.println("Press enter to continue...");
                scanner.nextLine();
            }
            switch (choice) {
                case 1 -> menuAddTeam();
                case 2 -> menuaddteamplayer();
                case 3 -> menuremoveplayer();
                case 4 -> menuviewteamlist();
                case 5 -> menuteamplayerlist();
                case 6 -> menuteamwinpercent();
                case 7 -> menuhighestscoringteam();
                case 8 -> menumostscoringplayers();
                case 9 -> menuplayeragecategory();
                case 10 -> menusumofallstatsoftheleague();
                default -> System.out.printf("Option %d not recognized!\n", choice);
            }
            System.out.println("Press enter to see menu again...");
            scanner.nextLine();
            System.out.println("\nBasketball core.objects.Team Roster management menu:\n");
            for (int i = 0; i < menuoptions.size(); i++) {
                System.out.println("\t" + (i) + ". " + menuoptions.get(i));
            }
            option = scanner.nextLine();
            choice = Integer.parseInt(option);
        }
        System.out.println("Thanks for using this menu program.");
    }

    */
/**
     * A menu option that allows the user to add a team to the league
     *//*

    public static void menuAddTeam() {
        boolean success;// variable used to check if the team is stored successfully
        String teamname;
        // team stats that will be stored using these variables
        int teamties;
        int teamwins;
        int teamlosses;
        do {// collects data from the user about the team like the name, ties, wins, and losses
            System.out.println("What is the name of the team:");
            teamname = scanner.nextLine().trim();
            System.out.println("How games has this team tied:");
            teamties = scanner.nextInt();
            scanner.nextLine();
            System.out.println("How many wins of that team:");
            teamwins = scanner.nextInt();
            scanner.nextLine();
            System.out.println("How many games has this team lost:");
            teamlosses = scanner.nextInt();
            scanner.nextLine();
            // stores the outcome of storingteam function whether it is successful or not
            success = core.Data.storeteamdata(teamname, teamties, teamwins, teamlosses);
            if (!success) {//if not successful means that the team already exists so tells the user to try again
                System.out.println("core.objects.Team already exists. Try Again.\n");
            }
        } while (!success);//runs the entire process again if the team already exists to make the user add a new team
        System.out.println("Stored a new team.\n");//states that team was stored successfully
    }
    */
/**
     * A menu option that allows the user to add a player to an existing team
     *//*

    public static void menuaddteamplayer() {
        boolean success; // variable used to check if the player is stored successfully
        String playername;
        String teamname;
        // player stats that will be stored using these variables
        int player2pointers;
        int player3pointers;
        int playerfreethrows;
        int playerage;
        int playerballpossesion;
        System.out.println("What is the name of the team with the player you want to add:");
        teamname = scanner.nextLine().trim();//stores the chosen team from the user
        if (core.Data.DoesTeamNameExist(teamname)) {//checks if the team name exists before adding a player to that team
            do {// collects data from the user about the player like the name, age, points, freethrows and ball possession
                System.out.println("Full name of the player:");
                playername = scanner.nextLine().trim();
                System.out.println("What is the age of the player:");
                playerage = scanner.nextInt();
                scanner.nextLine();
                System.out.println("How many 2 pointers has this player made");
                player2pointers = scanner.nextInt();
                scanner.nextLine();
                System.out.println("How many 3 pointers has the player made:");
                player3pointers = scanner.nextInt();
                scanner.nextLine();
                System.out.println("How many freethrows has the player made:");
                playerfreethrows = scanner.nextInt();
                scanner.nextLine();
                System.out.println("What is the ball possesion percentage of the player:");
                playerballpossesion = scanner.nextInt();
                scanner.nextLine();
                // stores the outcome of storingplayer function whether it is successful or not
                success = core.Data.storeplayerinteam(teamname, playername, playerage, player2pointers, player3pointers, playerfreethrows);
                if (!success) {//if not successful means that the player already exists so tells the user to try again
                    System.out.println("core.objects.Player already exists. Try Again.\n");
                }
            } while (!success);//runs the entire process again if the player already exists to make the user add a new player
            System.out.println("Stored player in specified team\n");//states that player was stored successfully
        } else {//states that team does not exist and tells the user to make team first
            System.out.println("core.objects.Team does not exist. Please make team first then try again.");
        }
    }
    */
/**
     * A menu option that allows the user to remove an existing player of a team
     *//*

    public static void menuremoveplayer(){
        String teamname;
        String playername;
        boolean success;//used to check if the player was removed successfully
        System.out.println("What team would you like the player to be removed from:");
        teamname = scanner.nextLine();//stores the chosen team from the team for the player to be removed
        if (core.Data.DoesTeamNameExist(teamname)) {//checks if the team name exists before removing a player to that team
            if (core.Data.teamplayers.get(teamname) != null) {//checks if there are no players in the team
                System.out.println("What player would you like to remove");
                playername = scanner.nextLine();//stores the player name to be removed
                success = core.Data.removeplayer(teamname, playername);//stores the outcome of whether player was removed or not
                if (success) {//states that player was removed
                    System.out.println("core.objects.Player has been removed successfully\n");
                } else {//states player does not exist for it to be removed
                    System.out.println("core.objects.Player does not exist in the team.\n");
                }
            } else{//states that there are no players in the team
                System.out.println("There are no players in the team.\n");
            }
        } else {//states that the team does not exist for this function to work
            System.out.println("This team does not exist. Try again.\n");
        }
    }
    */
/**
     * A menu option that allows the user to view the list of teams in the league with the team stats
     *//*

    public static void menuviewteamlist() {
        if (core.Data.teams.isEmpty()){//checks if there are any teams in the league if not then states that there are no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        } else{//if there are teams to list then lists them out with their specific stats
            System.out.println("Here is the list of all the teams with their stats:\n");
            //formatting make the list more clear and easy to visualize
            System.out.println(HEADER);
            System.out.println(TEAM_SEP);
            for(String name: core.Data.teams.keySet()){//loops through the teams hashmap and prints out all the teams in the system with their stats in a table design
                int [] values = core.Data.teams.get(name);
                System.out.printf(TEAM_FORMAT, name, values[0], values[1], values[2]);
                System.out.println("\n");
            }
        }
    }
    */
/**
     * A menu option that allows the user to view the list of players and their stats of an existing team
     *//*

    public static void menuteamplayerlist() {
        String teamname;
        HashMap<String, int[]> playerlist = new HashMap<>();//created hashmap to store the inner hashmap for the players of a team
        System.out.println("Which team's roster would you like to see");
        teamname = scanner.nextLine();//stores the team name from the user to be used to get the team players
        if (core.Data.DoesTeamNameExist(teamname)) {//checks if the team exists or not in the system
            if (core.Data.teamplayers.get(teamname) != null) {//if the team has players then only the code will run
                System.out.printf("\nHere is the list of the players in the team: %s\n", teamname);
                //formatting make the list more clear and easy to visualize
                System.out.println(PLAYER_HEADER);
                System.out.println(PLAYER_SEP);
                playerlist = core.Data.teamplayers.get(teamname);
                for (String playername : playerlist.keySet()) {//loops through the teams hashmap and prints out all the players in the system with their stats in a table design
                    int[] stats = playerlist.get(playername);
                    System.out.printf(PLAYER_FORMAT, playername, stats[0], stats[1], stats[2], stats[3], stats[4]);
                    System.out.println("\n");
                }
            } else {//states that the team has no players to list and the team is empty
                System.out.println("The team has no players to list, please add players first.\n");
            }
        } else {//states that the team does not exist for this function to work
            System.out.println("This team does not exist, please make team first, add players then look at the list.\n");
        }
    }

    */
/**
     * A menu option that allows the user to view the ranking of all the teams from best win percentage at the top
     * to the lowest win percentage at the bottom based on the number of games played
     *//*

    public static void menuteamwinpercent() {
        //reverses the map to make the value the key and the key the value so data is more accessible
        HashMap<Double, ArrayList<String>> ReverseMap = new HashMap<>();
        double ratio;//initializes a double variable
        if (!core.Data.teams.isEmpty()) {//checks if the team is empty, if not then runs the function
            for (String teamnames : core.Data.teams.keySet()) {//gets out all the teamnames from all the teams
                int[] teamstats = core.Data.teams.get(teamnames);//gets out all the stats for each of those teams
                //stores each team stat into a seperate variable to be used in calculations
                int tie = teamstats[0];
                int win = teamstats[1];
                int loss = teamstats[2];
                if ((tie + win + loss) != 0){//adds up all the ties, wins, and losses to get total number of games played for teams
                    ratio = (double) win / (tie + win + loss);//calculates the win percentage
                }
                else{//otherwise set the ratio to 0
                    ratio = 0;
                }
                ArrayList<String> teamsList;//initializes an arraylist to be used
                if (ReverseMap.containsKey(ratio)){//checks if the ratio exists in the reversemap as a key
                    teamsList = ReverseMap.get(ratio);//if it does then stores the value of the key in the arraylist
                } else {
                    teamsList = new ArrayList<>();//otherwise makes a new arraylist
                }
                teamsList.add(teamnames);//adds every teamname in the system to the list
                ReverseMap.put(ratio, teamsList);//inserts a key value into the hashmap with the ratio being the key and the list as the value
            }
            //sorts the keys in ascending order
            List<Double> sortedKeys = new ArrayList<>(ReverseMap.keySet());
            sortedKeys.sort(Double::compareTo);
            //some formatting to make it more clear and separates the values
            System.out.println("Here is the ranking of all the teams with their win ratios:\n");
            System.out.println(HEADERSTATS);
            System.out.println(TEAM_SEPERATE);
            //since the list is in ascending order we start from the end to get the highest win percentage as the first list item printed
            for (int x = (sortedKeys.size()); x > 0; x--){
                Double doublenum = sortedKeys.get(x - 1);//gets the ratio out of the list
                for (String team : ReverseMap.get(doublenum)){//loops through the arraylist of teams in values of the hashmap
                    int[] finalstatslist = core.Data.teams.get(team);//gets the stats from each of the teams
                    int gamesplayed = finalstatslist[1] + finalstatslist[0] + finalstatslist[2];//adds all the stats to get total value to be displayed
                    System.out.printf(TEAMSTATS_FORMAT, (sortedKeys.size()+1) - x, team, finalstatslist[1], gamesplayed, doublenum);
                    //prints out the information of the team and its win percentage and does it so that it's ranked from highest to lowest
                    System.out.println("\n");
                }
            }
        } else {//states that function cant be run because no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }

    */
/**
     * A menu option that allows the user to view the ranking of the highest scoring team based on the player points
     * of the team from highest to lowest
     *//*

    public static void menuhighestscoringteam(){
        if (!core.Data.teams.isEmpty()) {//checks if the team is empty, if not then runs the function
            if (!core.Data.teamplayers.isEmpty()) {//checks if the teamplauers is empty and if not then runs the function
                HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
                //reverses the map to make the value the key and the key the value so data is more accessible
                for (String teamname : core.Data.teamplayers.keySet()) {//gets out all the team names from the hashmap
                    int points = 0;
                    for (String playername : (core.Data.teamplayers.get(teamname)).keySet()) {//gets the playernames from the hashmap inside the hashmap
                        int[] statlist = (core.Data.teamplayers.get(teamname)).get(playername);//stores the stats of every player in the array
                        points += (2 * statlist[1]) + (3 * statlist[2]) + statlist[3];//adds up all the points of the players in that team by adding the 2pointers, 3pointers, and freethrows
                    }
                    ArrayList<String> teamList;//initializes an arraylist to be used
                    if (ReversePlayerMap.containsKey(points)) {//checks if the points exists in the reversemap as a key
                        teamList = ReversePlayerMap.get(points);//if it does then stores the value of the key in the arraylist which are the teams
                    } else {
                        teamList = new ArrayList<>();//otherwise makes a new arraylist
                    }
                    teamList.add(teamname);//adds every teamname in the system to the list
                    ReversePlayerMap.put(points, teamList);//inserts a key value into the hashmap with the total points being the key and the list as the value
                }
                //sorts the keys in ascending order
                List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
                sortedKeys.sort(Integer::compareTo);
                System.out.println("Here is the ranking of all the teams according to their points:\n");
                //adds formatting to make display more clear
                System.out.println(HEADERTEAMPOINT);
                System.out.println(TEAMPOINT_SEPERATE);
                //since the list is in ascending order we start from the end to get the highest scoring team as the first list item printed
                for (int x = (sortedKeys.size()); x > 0; x--) {
                    Integer Integernum = sortedKeys.get(x - 1);//gets the points out of the list
                    for (String team : ReversePlayerMap.get(Integernum)) {//loops through reversemap to the get all the data out
                        System.out.printf(TEAMPOINTFORMAT, (sortedKeys.size() + 1) - x, team, Integernum);
                        //prints out the highest scoring team and does it so that it's ranked from highest to lowest
                        System.out.println("\n");
                    }
                }
            } else {//states that function cant be run because no players in the team to add up the points
                System.out.println("**There are currently no players in the system, please go back to the menu to add some**");
            }
        } else {//states that function cant be run because no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }
    */
/**
     * A menu option that allows the user to view the ranking of the highest scoring players from highest to lowest
     *//*

    public static void menumostscoringplayers(){
        if (!core.Data.teams.isEmpty()){//checks if the team is empty, if not then runs the function
            if (!core.Data.teamplayers.isEmpty()){//checks if the teamplauers is empty and if not then runs the function
                HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
                //reverses the map to make the value the key and the key the value so data is more accessible
                for (String teamname : core.Data.teamplayers.keySet()){//gets out all the team names from the hashmap
                    for (String playername : (core.Data.teamplayers.get(teamname)).keySet()){//gets the playernames from the hashmap inside the hashmap
                        int[] statlist = (core.Data.teamplayers.get(teamname)).get(playername);//stores the stats of every player in the array
                        int points = (2 * statlist[1]) + (3 * statlist[2]) + statlist[3];//adds up all the points of the players in that team by adding the 2pointers, 3pointers, and freethrows
                        ArrayList<String> playerList;//initializes an arraylist to be used
                        if (ReversePlayerMap.containsKey(points)){//checks if the points exists in the reversemap as a key
                            playerList = ReversePlayerMap.get(points);//if it does then stores the value of the key in the arraylist which are the players
                        } else {
                            playerList = new ArrayList<>();//otherwise makes a new arraylist
                        }
                        playerList.add(playername);//adds every playername in the system to the list
                        ReversePlayerMap.put(points, playerList);//inserts a key value into the hashmap with the points being the key and the player list as the value
                    }
                }
                //sorts the keys in ascending order
                List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
                sortedKeys.sort(Integer::compareTo);
                System.out.println("Here is the ranking of all the players according to their points:\n");
                //adds formatting to make display more clear
                System.out.println(HEADERPOINT);
                System.out.println(POINT_SEPERATE);
                //since the list is in ascending order we start from the end to get the highest scoring player as the first list item printed
                for (int x = (sortedKeys.size()); x > 0; x--){
                    Integer Integernum = sortedKeys.get(x - 1);//gets the points out of the list
                    for (String player : ReversePlayerMap.get(Integernum)){//loops through reversemap to the get all the data out
                        System.out.printf(PLAYERPOINTFORMAT, (sortedKeys.size()+1) - x, player, Integernum);
                        //prints out the highest scoring players and does it so that it's ranked from highest to lowest
                        System.out.println("\n");
                    }
                }
            }else{//states that function cant be run because no players in the team to add up the points
                System.out.println("**There are currently no players in the system, please go back to the menu to add some**");
            }
        } else{//states that function cant be run because no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }
    */
/**
     * A menu option that allows the user to see the oldest players in the team to the youngest in a rank
     *//*

    public static void menuplayeragecategory(){
        if (!core.Data.teams.isEmpty()){//checks if the team is empty, if not then runs the function
            if (!core.Data.teamplayers.isEmpty()){//checks if the teamplauers is empty and if not then runs the function
                HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
                //reverses the map to make the value the key and the key the value so data is more accessible
                for (String teamname : core.Data.teamplayers.keySet()){//gets out all the team names from the hashmap
                    for (String playername : (core.Data.teamplayers.get(teamname)).keySet()){//gets the playernames from the hashmap inside the hashmap
                        int[] statlist = (core.Data.teamplayers.get(teamname)).get(playername);//stores the stats of every player in the array
                        int age = statlist[0];
                        ArrayList<String> playerList;//initializes an arraylist to be used
                        if (ReversePlayerMap.containsKey(age)){//checks if the age exists in the reversemap as a key
                            playerList = ReversePlayerMap.get(age);//if it does then stores the value of the key in the arraylist which are the players
                        } else {
                            playerList = new ArrayList<>();//otherwise makes a new arraylist
                        }
                        playerList.add(playername);//adds every playername in the system to the list
                        ReversePlayerMap.put(age, playerList);//inserts a key value into the hashmap with the age being the key and the player list as the value
                    }
                }
                //sorts the keys in ascending order
                List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
                sortedKeys.sort(Integer::compareTo);
                System.out.println("Here is the ranking of all the players according to their ages\n");
                //adds formatting to make display more clear
                System.out.println(HEADERAGE);
                System.out.println(AGE_SEPERATE);
                //since the list is in ascending order we start from the end to get the oldest player as the first list item printed
                for (int x = (sortedKeys.size()); x > 0; x--){
                    Integer Integernum = sortedKeys.get(x - 1);//gets the age out of the list
                    for (String ager : ReversePlayerMap.get(Integernum)){
                        System.out.printf(AGEFORMAT, (sortedKeys.size()+1) - x, ager, Integernum);
                        //prints out the oldest players and does it so that it's ranked from highest to lowest
                        System.out.println("\n");
                    }
                }
            }else{//states that function cant be run because no players in the team to add up the points
                System.out.println("**There are currently no players in the system, please go back to the menu to add some**");
            }
        } else{//states that function cant be run because no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }
    */
/**
     * A menu option that allows the user to view the summation of all data stored previously like total teams, total players etc...
     *//*

    public static void menusumofallstatsoftheleague(){
        int points = 0; //the reason all of these are zeros are in case no teams or players are added to the system
        int numofteams = 0;
        int numofplayers = 0;
        int numofwins = 0;
        int numofties = 0;
        int numofloss = 0;
        for (String teamnames : core.Data.teams.keySet()){//for each team in the hashmap data.teams
            numofteams += 1;//number of teams counter plus one
            numofwins += core.Data.teams.get(teamnames)[1];//number of wins counter plus what the current team has
            numofties += core.Data.teams.get(teamnames)[0];//number of ties counter plus what the current team has
            numofloss += core.Data.teams.get(teamnames)[2];//number of losses counter plus what the current team has
        }
        for (String teamnamer : core.Data.teamplayers.keySet()){//for each team in the hashmap data.teamplayer
            for(String playername: core.Data.teamplayers.get(teamnamer).keySet()){//for each player in each team
                numofplayers += 1;//number of players counter plus one
                int [] playerstats = core.Data.teamplayers.get(teamnamer).get(playername);//makes the stats of each player into a easily readable variable
                points += ((2*playerstats[1]) + (3*playerstats[2]) + playerstats[3]);//two points added for each 2pointer, 3 for 3s, and 1s for freethrows
            }
        }
        System.out.println("Here is the culmination of all the League's Stats");//this is all the formatting
        System.out.println(LEAGUEPOINT);
        System.out.println(LEAGUE_SEPERATE);
        System.out.printf(LEAGUEFORMAT, numofteams, numofplayers, numofwins, numofloss, numofties, points);
        System.out.println("\n");
    }
}
*/
