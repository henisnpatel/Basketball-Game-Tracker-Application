import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;


/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: April 11, 2024
 * Tutorial: 04
 */

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final String PLAYER_FORMAT = "%-10s\t%-14s\t%-3s\t%-6s\t%-9s\t%-10s";
    private static final String PLAYER_HEADER = String.format(PLAYER_FORMAT,"Team", "Playername", "Age", "2Pointers", "3Pointers", "Freethrows");
    private static String PLAYER_SEP = "";
    static {
        for (int i = 0; i<PLAYER_HEADER.length(); i++){
            PLAYER_SEP += "-";
        }
    }
    private static final String TEAM_FORMAT = "%-10s\t%-4s\t%-4s\t%-6s";
    private static final String HEADER = String.format(TEAM_FORMAT, "Team", "Ties", "Wins", "Losses");
    private static String TEAM_SEP = "";
    static {
        for (int i = 0; i<HEADER.length(); i++){
            TEAM_SEP += "-";
        }
    }

    private static final String TEAMSTATS_FORMAT = "%-4s\t%-10s\t%-6s\t%-4s\t%-6s";
    private static final String HEADERSTATS = String.format(TEAMSTATS_FORMAT, "Ranking", "Team", "Wins", "Games", "Ratio");
    private static String TEAM_SEPERATE = "";
    static {
        for (int i = 0; i<HEADERSTATS.length(); i++){
            TEAM_SEPERATE += "-";
        }
    }

    private static final String PLAYERPOINTFORMAT = "%-6s\t%-10s\t%-6s";
    private static final String HEADERPOINT = String.format(PLAYERPOINTFORMAT, "Ranking", "Player", "Points");
    private static String POINT_SEPERATE = "";
    static {
        for (int i = 0; i<HEADERPOINT.length(); i++){
            POINT_SEPERATE += "-";
        }
    }
    private static final String AGEFORMAT = "%-6s\t%-10s\t%-6s";
    private static final String HEADERAGE = String.format(AGEFORMAT, "Ranking", "Player", "Age");
    private static String AGE_SEPERATE = "";
    static {
        for (int i = 0; i<HEADERAGE.length(); i++){
            AGE_SEPERATE += "-";
        }
    }
    private static final String TEAMPOINTFORMAT = "%-6s\t%-10s\t%-6s";
    private static final String HEADERTEAMPOINT= String.format(TEAMPOINTFORMAT, "Ranking", "Team", "Points");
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

    private static Data data = new Data();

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
        menuoptions.add("Load");
        menuoptions.add("Save");

    }

    public static void displaymenu(File file) {
        if (file != null){//checks if theres a file
            load(file);
        }
        System.out.println("\nBasketball Team Roster management menu:\n");
        for (int i = 0; i < menuoptions.size(); i++) {
            System.out.println("\t" + (i) + ". " + menuoptions.get(i));
        }
        String option = scanner.nextLine();
        while(option.isEmpty()){
            option = scanner.nextLine();
        }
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
                case 11 -> load();
                case 12 -> save();
                default -> System.out.printf("Option %d not recognized!\n", choice);
            }
            System.out.println("Press enter to see menu again...");
            scanner.nextLine();
            System.out.println("\nBasketball Team Roster management menu:\n");
            for (int i = 0; i < menuoptions.size(); i++) {
                System.out.println("\t" + (i) + ". " + menuoptions.get(i));
            }
            option = scanner.nextLine();
            while(option.isEmpty()){
                option = scanner.nextLine();
            }
            choice = Integer.parseInt(option);
        }
        System.out.println("Thanks for using this menu program.");
    }

    /**
     * saves the current menu status to a file
     */
    private static void save() {
        String filename;
        File file;
        do{
            do{
                System.out.println("Enter a filename:");
                filename = scanner.nextLine().trim();
            }while (filename.isEmpty());
            file = new File(filename);
        }while (file.exists() && !file.canWrite());
        if(Filesaver.save(file, data)){
            System.out.printf("Saved to file %s%n", filename);
        }else {
            System.err.printf("Failed to Save to file %s%n", filename);
        }
    }

    /**
     * loads the existing data from a data.csv file
     */
    private static void load() {
        String filename;
        File file;
        do{
            do{
                System.out.println("Enter a filename:");
                filename = scanner.nextLine().trim();
            }while (filename.isEmpty());
            file = new File(filename);
        }while (!file.exists() || !file.canRead());
        load(file);
    }

    /**
     * this basically does the reading of the data file and loads the data and tells whether successful or not
     * @param file gets the file that will be used for loading data
     */
    private static void load(File file){
        Data data = Fileloader.load(file);
        if(data == null){
            System.err.printf("Failed to load data from file %s%n", file);
        }else{
            System.out.printf("Loaded data from file %s%n", file);
            Menu.data = data;
        }
    }

    /**
     * A menu option that allows the user to add a team to the league
     */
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
            while(teamname.isEmpty()){
                teamname = scanner.nextLine().trim();
            }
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
            success = data.storeteamdata(teamname, teamties, teamwins, teamlosses);
            if (!success) {//if not successful means that the team already exists so tells the user to try again
                System.out.println("Team already exists. Try Again.\n");
            }
        } while (!success);//runs the entire process again if the team already exists to make the user add a new team
        System.out.println("Stored a new team.\n");//states that team was stored successfully
    }
    /**
     * A menu option that allows the user to add a player to an existing team
     */
    public static void menuaddteamplayer() {
        boolean success; // variable used to check if the player is stored successfully
        String playername;
        String teamname;
        // player stats that will be stored using these variables
        int player2pointers;
        int player3pointers;
        int playerfreethrows;
        int playerage;
        System.out.println("What is the name of the team with the player you want to add:");
        teamname = scanner.nextLine().trim();//stores the chosen team from the user
        while(teamname.isEmpty()){
            teamname = scanner.nextLine().trim();
        }
        if (data.DoesTeamNameExist(teamname)) {//checks if the team name exists before adding a player to that team
            do {// collects data from the user about the player like the name, age, points, freethrows and ball possession
                System.out.println("Full name of the player:");
                playername = scanner.nextLine().trim();
                while(playername.isEmpty()){
                    playername = scanner.nextLine().trim();
                }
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
                // stores the outcome of storingplayer function whether it is successful or not
                success = data.storeplayerinteam(teamname, playername, playerage, player2pointers, player3pointers, playerfreethrows);
                if (!success) {//if not successful means that the player already exists so tells the user to try again
                    System.out.println("Player already exists. Try Again.\n");
                }
            } while (!success);//runs the entire process again if the player already exists to make the user add a new player
            System.out.println("Stored player in specified team\n");//states that player was stored successfully
        } else {//states that team does not exist and tells the user to make team first
            System.out.println("Team does not exist. Please make team first then try again.");
        }
    }
    /**
     * A menu option that allows the user to remove an existing player of a team
     */
    public static void menuremoveplayer(){
        String teamname;
        String playername;
        boolean success;//used to check if the player was removed successfully
        System.out.println("What team would you like the player to be removed from:");
        teamname = scanner.nextLine();//stores the chosen team from the team for the player to be removed
        while(teamname.isEmpty()){
            teamname = scanner.nextLine().trim();
        }
        if (data.DoesTeamNameExist(teamname)) {//checks if the team name exists before removing a player to that team
            if (data.teamplayers.get(teamname) != null) {//checks if there are no players in the team
                System.out.println("What player would you like to remove");
                playername = scanner.nextLine();//stores the player name to be removed
                while(playername.isEmpty()){
                    playername = scanner.nextLine().trim();
                }
                success = data.removeplayer(teamname, playername);//stores the outcome of whether player was removed or not
                if (success) {//states that player was removed
                    System.out.println("Player has been removed successfully\n");
                } else {//states player does not exist for it to be removed
                    System.out.println("Player does not exist in the team.\n");
                }
            } else{//states that there are no players in the team
                System.out.println("There are no players in the team.\n");
            }
        } else {//states that the team does not exist for this function to work
            System.out.println("This team does not exist. Try again.\n");
        }
    }
    /**
     * A menu option that allows the user to view the list of teams in the league with the team stats
     */
    public static void menuviewteamlist() {
        if (data.isteamsempty()){//checks if there are any teams in the league if not then states that there are no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        } else{//if there are teams to list then lists them out with their specific stats
            System.out.println("Here is the list of all the teams with their stats:\n");
            //formatting make the list more clear and easy to visualize
            System.out.println(HEADER);
            System.out.println(TEAM_SEP);
            ArrayList<ArrayList<Object>> values = data.getteamlist();
            for(int i =0; i<values.size(); i++){//loops through the teams hashmap and prints out all the teams in the system with their stats in a table design
                System.out.printf(TEAM_FORMAT, values.get(i).get(0), values.get(i).get(1), values.get(i).get(2), values.get(i).get(3));
                System.out.println("\n");
            }
        }
    }
    /**
     * A menu option that allows the user to view the list of players and their stats of an existing team
     */
    public static void menuteamplayerlist() {
        String teamname;
        System.out.println("Which team's roster would you like to see");
        teamname = scanner.nextLine();//stores the team name from the user to be used to get the team players
        while(teamname.isEmpty()){
            teamname = scanner.nextLine().trim();
        }
        if (data.DoesTeamNameExist(teamname)) {//checks if the team exists or not in the system
            if (data.teamplayers.get(teamname) != null) {//if the team has players then only the code will run
                System.out.printf("\nHere is the list of the players in the team: %s\n", teamname);
                //formatting make the list more clear and easy to visualize
                System.out.println(PLAYER_HEADER);
                System.out.println(PLAYER_SEP);

                ArrayList<ArrayList<Object>> playerlist = data.getplayerlist(teamname);
                for(int i =0; i<playerlist.size(); i++){
                    System.out.printf(PLAYER_FORMAT, playerlist.get(i).get(0), playerlist.get(i).get(1), playerlist.get(i).get(2), playerlist.get(i).get(3), playerlist.get(i).get(4), playerlist.get(i).get(5));
                    System.out.println("\n");
                }
            } else {//states that the team has no players to list and the team is empty
                System.out.println("The team has no players to list, please add players first.\n");
            }
        } else {//states that the team does not exist for this function to work
            System.out.println("This team does not exist, please make team first, add players then look at the list.\n");
        }
    }

    /**
     * A menu option that allows the user to view the ranking of all the teams from best win percentage at the top
     * to the lowest win percentage at the bottom based on the number of games played
     */
    public static void menuteamwinpercent() {
        if (!data.teams.isEmpty()) {//checks if the team is empty, if not then runs the function
            System.out.println("Here is the ranking of all the teams with their win ratios:\n");
            System.out.println(HEADERSTATS);
            System.out.println(TEAM_SEPERATE);
            ArrayList<ArrayList<Object>> values = data.getwinpercentlist();
            for(int i =0; i<data.getwinpercentlist().size(); i++){
                System.out.printf(TEAMSTATS_FORMAT, values.get(i).get(0), values.get(i).get(1), values.get(i).get(2), values.get(i).get(3), values.get(i).get(4));
                //prints out the information of the team and its win percentage and does it so that it's ranked from highest to lowest
                System.out.println("\n");
            }
        } else {//states that function cant be run because no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }

    /**
     * A menu option that allows the user to view the ranking of the highest scoring team based on the player points
     * of the team from highest to lowest
     */
    public static void menuhighestscoringteam(){
        if (!data.teams.isEmpty()) {//checks if the team is empty, if not then runs the function
            if (!data.teamplayers.isEmpty()) {//checks if the teamplauers is empty and if not then runs the function
                System.out.println("Here is the ranking of all the teams according to their points:\n");
                //adds formatting to make display more clear
                System.out.println(HEADERTEAMPOINT);
                System.out.println(TEAMPOINT_SEPERATE);
                //since the list is in ascending order we start from the end to get the highest scoring team as the first list item printed
                ArrayList<ArrayList<Object>> values = data.gethighestscoringteam();
                if (values == null){
                    System.out.println("The list is empty");
                } else {
                    for (int i = 0; i < data.gethighestscoringteam().size(); i++) {
                        System.out.printf(TEAMPOINTFORMAT, values.get(i).get(0), values.get(i).get(1), values.get(i).get(2));
                        //prints out the information of the team and its win percentage and does it so that it's ranked from highest to lowest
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
    /**
     * A menu option that allows the user to view the ranking of the highest scoring players from highest to lowest
     */
    public static void menumostscoringplayers(){
        if (!data.teams.isEmpty()){//checks if the team is empty, if not then runs the function
            if (!data.teamplayers.isEmpty()){//checks if the teamplauers is empty and if not then runs the function
                System.out.println("Here is the ranking of all the players according to their points:\n");
                //adds formatting to make display more clear
                System.out.println(HEADERPOINT);
                System.out.println(POINT_SEPERATE);
                //since the list is in ascending order we start from the end to get the highest scoring player as the first list item printed
                ArrayList<ArrayList<Object>> values = data.getmostscoringplayers();
                for(int i =0; i<data.getmostscoringplayers().size(); i++){
                    System.out.printf(PLAYERPOINTFORMAT, values.get(i).get(0), values.get(i).get(1), values.get(i).get(2));
                    //prints out the information of the team and its win percentage and does it so that it's ranked from highest to lowest
                    System.out.println("\n");
                }
            }else{//states that function cant be run because no players in the team to add up the points
                System.out.println("**There are currently no players in the system, please go back to the menu to add some**");
            }
        } else{//states that function cant be run because no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }

    /**
     * A menu option that allows the user to see the oldest players in the team to the youngest in a rank
     */
    public static void menuplayeragecategory(){
        if (!data.teams.isEmpty()){//checks if the team is empty, if not then runs the function
            if (!data.teamplayers.isEmpty()){//checks if the teamplauers is empty and if not then runs the function
                System.out.println("Here is the ranking of all the players according to their ages from youngest to oldest\n");
                //adds formatting to make display more clear
                System.out.println(HEADERAGE);
                System.out.println(AGE_SEPERATE);
                //since the list is in ascending order we start from the end to get the oldest player as the first list item printed
                ArrayList<ArrayList<Object>> values = data.getplayeragecategory();
                for(int i =0; i<data.getplayeragecategory().size(); i++){
                    System.out.printf(AGEFORMAT, values.get(i).get(0), values.get(i).get(1), values.get(i).get(2));
                    //prints out the information of the team and its win percentage and does it so that it's ranked from highest to lowest
                    System.out.println("\n");
                }
            }else{//states that function cant be run because no players in the team to add up the points
                System.out.println("**There are currently no players in the system, please go back to the menu to add some**");
            }
        } else{//states that function cant be run because no teams in the system
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }
    /**
     * A menu option that allows the user to view the summation of all data stored previously like total teams, total players etc...
     */
    public static void menusumofallstatsoftheleague(){

        ArrayList<Object> values = data.getsumofallstatsoftheleague();
        System.out.println("Here is the culmination of all the League's Stats");//this is all the formatting
        System.out.println(LEAGUEPOINT);
        System.out.println(LEAGUE_SEPERATE);
        System.out.printf(LEAGUEFORMAT, values.get(0), values.get(1), values.get(2), values.get(3), values.get(4), values.get(5));
        System.out.println("\n");
    }
}