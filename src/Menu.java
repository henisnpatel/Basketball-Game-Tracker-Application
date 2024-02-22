import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: February 29th, 2024
 * Tutorial: 04
 */

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);

    public static final ArrayList<String> menuoptions = new ArrayList<>();
    static {
        menuoptions.add("Exit");
        menuoptions.add("Add a basketball team");
        menuoptions.add("Add a player for the team roster");
        menuoptions.add("View list of the teams");
        menuoptions.add("View list of the players in a team");
        menuoptions.add("See the team's stats");
        menuoptions.add("See the team player stats");
        menuoptions.add("How many teams are there");
        menuoptions.add("View team with most wins");
        menuoptions.add("Top 5 most scoring players of that winning team");
    }

    public static void displaymenu() {
        System.out.println("\nBasketball Team Roster management menu:\n");
        for (int i=0; i < menuoptions.size(); i++) {
            System.out.println("\t" + (i) + ". " + menuoptions.get(i));
        }
        int choice = scanner.nextInt();
        while (choice != 0) {
            if(choice>0 && choice<menuoptions.size()){
                System.out.printf("Selected option %d. %s\n", choice, menuoptions.get(choice));
                System.out.println("Press enter to continue");
                scanner.nextLine();
                scanner.nextLine();
            }
            switch (choice) {
                case 1 -> menuAddTeam();
                case 2 -> menuaddteamplayer();
                case 3 -> menuviewteamlist();
                case 4 -> menuteamplayerlist();
                case 5 -> menuviewteamstats();
                case 6 -> menuviewteamplayerstats();
                case 7 -> menunumberofteams();
                case 8 -> menuhighestscoringteam();
                case 9 -> menutop5scoringplayers();
                default -> System.out.printf("Option %d not recognized!\n", choice);
            }
            System.out.println("Press enter to see menu again.");
            scanner.nextLine();
            scanner.nextLine();
            System.out.println("\nBasketball Team Roster management menu:\n");
            for (int i = 0; i < menuoptions.size(); i++) {
                System.out.println("\t" + (i) + ". " + menuoptions.get(i));
            }
            choice = scanner.nextInt();
        }
        System.out.println("Thanks for using this menu program.");
    }


    public static int menuAddTeam(){
        System.out.println("What is the name of the team:");
        String teamname = scanner.nextLine();
        System.out.println("How many points has this team scored:");
        int teampoints = scanner.nextInt();
        System.out.println("How many wins of that team:");
        int teamwins = scanner.nextInt();
        System.out.println("How many games has this team lost:");
        int teamlosses = scanner.nextInt();
        Data.storeteamdata(teamname, teampoints, teamwins, teamlosses);
    }

    public static void menuaddteamplayer(){
        System.out.println("What is the name of the team:");
        String playername = scanner.nextLine();
        System.out.println("How many points has this team scored:");
        int playerbirthdate = scanner.nextInt();
        System.out.println("How many wins of that team:");
        int playernumber = scanner.nextInt();
        System.out.println("How many games has this team lost:");
        int playerpoints = scanner.nextInt();
        Data.storeplayerdata(playername, playerbirthdate, playernumber, playerpoints);

    }

    public static void menuviewteamlist(){

    }

    public static void menuteamplayerlist(){
    }

    public static void menuviewteamstats(){
    }

    public static void menuviewteamplayerstats(){
    }

    public static void menunumberofteams(){
    }

    public static void menuhighestscoringteam(){
    }

    public static void menutop5scoringplayers(){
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


    public static String optMessage = """
            Store and access teams, team stats, and players
            """;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(optMessage);
        for (int i = 0; i < menuoptions.size(); i++) {
            sb.append(String.format("\t%d. %s\n", i, menuoptions.get(i)));
        }
        optMessage = sb.toString();
    }

    public static void menuloop() {
        System.out.println(optMessage);

    }

}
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