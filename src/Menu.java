import java.util.Scanner;
import java.util.ArrayList;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: February 29th, 2024
 * Tutorial: 04
 */

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);
    private static final String TEAM_FORMAT = "%-10s\t%-6s\t%-4s\t%-6s";
    private static final String HEADER = String.format(TEAM_FORMAT, "Team", "Points", "Wins", "Losses");
    private static String TEAM_SEP = "";
    static {
        for (int i = 0; i<HEADER.length(); i++){
            TEAM_SEP += "-";
        }
    }

    private static final ArrayList<String> menuoptions = new ArrayList<>();

    static {
        menuoptions.add("Exit");
        menuoptions.add("Add a basketball team");
        menuoptions.add("Add a player for the team roster");
        menuoptions.add("View list of the teams");
        menuoptions.add("View list of the players in a team");
        menuoptions.add("View specific player stats");
        menuoptions.add("Whats the ranking of the teams based on win/loss ratios");
        menuoptions.add("View team with most wins");
        menuoptions.add("Top 5 most scoring players");
        menuoptions.add("See number of rookie players and number of players nearing retirement");
    }

    public static void displaymenu() {
        System.out.println("\nBasketball Team Roster management menu:\n");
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
                case 3 -> menuviewteamlist();
                case 4 -> menuteamplayerlist();
                case 5 -> menuviewteamplayerstats();
                case 6 -> menunumberofteams();
                case 7 -> menuhighestscoringteam();
                case 8 -> menutop5scoringplayers();
                case 9 -> menuplayeragecategory();
                default -> System.out.printf("Option %d not recognized!\n", choice);
            }
            System.out.println("Press enter to see menu again...");
            scanner.nextLine();
            System.out.println("\nBasketball Team Roster management menu:\n");
            for (int i = 0; i < menuoptions.size(); i++) {
                System.out.println("\t" + (i) + ". " + menuoptions.get(i));
            }
            option = scanner.nextLine();
            choice = Integer.parseInt(option);
        }
        System.out.println("Thanks for using this menu program.");
    }


    public static void menuAddTeam() {
        boolean success;
        String teamname;
        int teampoints;
        int teamwins;
        int teamlosses;
        do {
            System.out.println("What is the name of the team:");
            teamname = scanner.nextLine().trim();
            System.out.println("How many points has this team scored:");
            teampoints = scanner.nextInt();
            scanner.nextLine();
            System.out.println("How many wins of that team:");
            teamwins = scanner.nextInt();
            scanner.nextLine();
            System.out.println("How many games has this team lost:");
            teamlosses = scanner.nextInt();
            scanner.nextLine();
            success = Data.storeteamdata(teamname, teampoints, teamwins, teamlosses);
            if (!success) {
                System.out.println("Team already exists. Try Again.\n");
            }
        } while (!success);
        System.out.println("Stored a new team.\n");
    }

    public static void menuaddteamplayer() {
        boolean success;
        String playername;
        String teamname;
        int playerpoints;
        int player3pointers;
        int playerfreethrows;
        int playerage;
        int playerballpossesion;
        System.out.println("What is the name of the team with the player you want to add:");
        teamname = scanner.nextLine().trim();
        if (Data.DoesTeamNameExist(teamname)) {
            do {
                System.out.println("Full name of the player:");
                playername = scanner.nextLine().trim();
                System.out.println("What is the age of the player:");
                playerage = scanner.nextInt();
                scanner.nextLine();
                System.out.println("How many points has the player scored:");
                playerpoints = scanner.nextInt();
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
                success = Data.storeplayerinteam(teamname, playername, playerage, playerpoints, player3pointers, playerfreethrows, playerballpossesion);
                if (!success) {
                    System.out.println("Player already exists. Try Again.\n");
                }
            } while (!success);
            System.out.println("Stored player in specified team\n");
        } else {
            System.out.println("Team does not exist. Please make team first then try again.");
        }
    }
    public static void menuviewteamlist() {
        if (Data.teams.isEmpty()){
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        } else{
            System.out.println("Here is the list of all the teams with their stats:\n");
            System.out.println(HEADER);
            System.out.println(TEAM_SEP);
            for(String name: Data.teams.keySet()){
                int [] values = Data.teams.get(name);
                System.out.printf(TEAM_FORMAT, name, values[0], values[1], values[2]);
                System.out.println("\n");
            }
        }
    }

    public static void menuteamplayerlist() {


        /*String teamname;
        System.out.println("Which team's roster would you like to see");
        teamname = scanner.nextLine();
        if (!Data.teams.isEmpty()) {
            if (Data.DoesTeamNameExist(teamname)) {
                if (Data.DoesTeamHavePlayers(teamname)) {
                    int x = 4 + teamname.length();
                    String Player_format = String.format("%%-%ds\t%%-5s\t%%-3s\t%%-3s\t%%-4s", x);
                    String Player_HEADER = String.format(Player_format, "Player","Age", "Points", "Three-Pointers", "Free-throw", "Ball-posession (%)");
                    String Player_sep = "";
                    for (int i = 0; i < Player_format.length(); i++){
                        Player_sep += "-";
                    }
                    System.out.println("Here is the list of all the players in their teams:\n");


//                    ArrayList<String> List = Data.teamplayers.get(teamname);
//                    System.out.println("The names of the players on this team are:");
//                    for (String s : List) {
//                        System.out.println("--" + s);

                }
            } else {
                System.out.println("This team has no players added to it, please go back to the menu and add them");
            }
        }
        else {
            System.out.println("**There is no team of such name in the system, please go back to the menu and add it**");
        }
        else{
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }*/




        /*else if (!Data.teams.containsKey(teamname)){
            System.out.println("This team does not exist, please make this team first then add players");
        } else {

            PrintTeamPlayers(teamname);
        }

        String teamname;
        System.out.println("Which team's roster would you like to see");
        teamname = scanner.nextLine();


        if (Data.teams.isEmpty()){
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
        if (Data.DoesTeamNameExist(teamname)) {
            if (Data.DoesTeamHavePlayers(teamname)) {
                ArrayList<String> List = Data.teamplayers.get(teamname);
                System.out.println("The names of the players on this team are:");
                for (String s : List) {
                    System.out.println("--" + s);
                }
            }
            else {
                System.out.println("This team has no players added to it, please go back to the menu and add them");
            }
        }
        else {
            System.out.println("**There is no team of such name in the system, please go back to the menu and add it**");
        }*/


        /*System.out.println("Would like you to see our list of teams? (Type yes or no)");
        String teamlist = scanner.nextLine();
        if ((teamlist.equals("yes") || teamlist.equals("Yes")) && !(Data.teams.isEmpty())) {
            menuviewteamlist();
            System.out.println("Which team would you like to see the player roster for?");
            String teamname1 = scanner.nextLine();
            PrintTeamPlayers(teamname1);
        } else if (Data.teams.isEmpty()) {
            menuviewteamlist();
        } else if ((teamlist.equals("no") || teamlist.equals("No")) && !(Data.teams.isEmpty())){
            System.out.println("Which team would you like to see the player roster for?");
            String teamname = scanner.nextLine();
            PrintTeamPlayers(teamname);
        }*/

    }

    /*public static void PrintTeamPlayers(String teamname) {
        if (Data.DoesTeamNameExist(teamname)) {
            if (Data.DoesTeamHavePlayers(teamname)) {
                ArrayList<String> List = Data.teamplayers.get(teamname);
                System.out.println("The names of the players on this team are:");
                for (String s : List) {
                    System.out.println("--" + s);
                }
            } else {
                System.out.println("This team has no players added to it, please go back to the menu and add them");
            }
        } else {
            System.out.println("**There is no team of such name in the system, please go back to the menu and add it**");
        }
    }*/
    public static void menuviewplayerstats(){
    }

    public static void menunumberofteams(){
    }

    public static void menuhighestscoringteam(){
    }

    public static void menutop5scoringplayers(){
    }
    public static void menuplayeragecategory(){
    }

}










    /*
overall layout idea
--would oyu like to add a team to the roster
sub options:
        --name player, and some extra details
--would you like to add a player to a team
sub optoins:
        --team they would like to be added to
--would you like to remove a player from a team
sub options:
        --team from which they are leaving and being added to (might add some extra options
(for this i was thinking that we can add a feature where players can
switch teams while still holding their previous stats)

--would you like to add a game played
sub options:
        would you like to update individual player stats and team stats?
                **add all the shi from the participation 3**
(individual player stats should only be updated after a game is played)

--would you like to check the stats of a player or a team
sub options:
        would you like to check the stats of a player
                *add options for points, 3s, freethrows etc*
or
        would you like to check the stats of a team
                **add options for team*
etc etc etc, we can keep going for each of these

 */



//    public static void AddAGame(){
//        Scanner scanner = new Scanner(System.in);
//    }
//    public static ArrayList<String>
//    HashMap<String, ArrayList<String>> teams = new HashMap<>();
//    HashMap<String, String[]> teamstats = new HashMap<>();
//
//}



//team
/*
    player in team
        add player
                would you like to add another one?
return arralist

HashMAp.add(arraylist)

    who scored the most on the team?
how many points did they score
        Who scored the most points?
        (grab the player with the most points for each team and compare them)
return player name with the most out of all teams
*/
/*

if files are empty
then ask for two teams

then once teams are in the systsem, then disply menu itmes after that


public static void addtohashmap(String team){
    
    ask for for team name
    asl to add players
    
 
    behind the scenes:
    this is for when they we ask them for player names
    Hasmap add team:[player player player]
    however we will also create a second hasmap for storing that team's stats
    Hashmap = {team stats}
     
    
}
*/