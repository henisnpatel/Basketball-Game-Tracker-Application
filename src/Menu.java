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
    private static final String PLAYER_FORMAT = "%-14s\t%-3s\t%-6s\t%-9s\t%-10s\t%-8s";
    private static final String PLAYER_HEADER = String.format(PLAYER_FORMAT, "Playername", "Age", "Points", "3Pointers", "Freethrows", "Ballposs");
    private static String PLAYER_SEP = "";
    static {
        for (int i = 0; i<PLAYER_HEADER.length(); i++){
            PLAYER_SEP += "-";
        }
    }
    private static final String TEAM_FORMAT = "%-10s\t%-6s\t%-4s\t%-6s";
    private static final String HEADER = String.format(TEAM_FORMAT, "Team", "Points", "Wins", "Losses");
    private static String TEAM_SEP = "";
    static {
        for (int i = 0; i<HEADER.length(); i++){
            TEAM_SEP += "-";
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


    private static final ArrayList<String> menuoptions = new ArrayList<>();

    static {
        menuoptions.add("Exit");
        menuoptions.add("Add a basketball team");
        menuoptions.add("Add a player for the team roster");
        menuoptions.add("Remove a player from a team");
        menuoptions.add("View list of the teams");
        menuoptions.add("View list of the players in a team");
        menuoptions.add("Whats the ranking of the teams based on wins");
        menuoptions.add("View the team with the most scoring players");
        menuoptions.add("Which player would be positioned as shooting guard in a team");
        menuoptions.add("How many players playing in the league");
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
                case 3 -> menuremoveplayer();
                case 4 -> menuviewteamlist();
                case 5 -> menuteamplayerlist();
                case 6 -> menuteamwinranking();
                case 7 -> menuhighestscoringteam();
                case 8 -> menuplayerposition();
                case 9 -> menunumofplayers();
                case 10 -> menutop5scoringplayers();
                case 11 -> menuplayeragecategory();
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
        int teamties;
        int teamwins;
        int teamlosses;
        do {
            System.out.println("What is the name of the team:");
            teamname = scanner.nextLine().trim();
            System.out.println("How many ties has the team made:");
            teamties = scanner.nextInt();
            scanner.nextLine();
            System.out.println("How many wins of that team:");
            teamwins = scanner.nextInt();
            scanner.nextLine();
            System.out.println("How many games has this team lost:");
            teamlosses = scanner.nextInt();
            scanner.nextLine();
            success = Data.storeteamdata(teamname, teamties, teamwins, teamlosses);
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

    public static void menuremoveplayer(){
        String teamname;
        String playername;
        boolean success;
        System.out.println("What team would you like the player to be removed from:");
        teamname = scanner.nextLine();
        if (Data.DoesTeamNameExist(teamname)) {
            System.out.println("What player would you like to remove");
            playername = scanner.nextLine();
            success = Data.removeplayer(teamname, playername);
            if (success){
                System.out.println("Player has been removed successfully\n");
            } else{
                System.out.println("Player does not exist in the team.\n");
            }
        } else {
            System.out.println("This team does not exist. Try again.\n");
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
        String teamname;
        HashMap<String, int[]> playerlist = new HashMap<>();
        System.out.println("Which team's roster would you like to see");
        teamname = scanner.nextLine();
        if (Data.DoesTeamNameExist(teamname)) {
            if (Data.teamplayers.get(teamname) != null) {
                System.out.printf("\nHere is the list of the players in the team: %s\n", teamname);
                System.out.println(PLAYER_HEADER);
                System.out.println(PLAYER_SEP);
                playerlist = Data.teamplayers.get(teamname);
                for (String playername : playerlist.keySet()) {
                    int[] stats = playerlist.get(playername);
                    System.out.printf(PLAYER_FORMAT, playername, stats[0], stats[1], stats[2], stats[3], stats[4]);
                    System.out.println("\n");
                }
            } else {
                System.out.println("The team has no players to list, please add players first.\n");
            }
        } else {
            System.out.println("This team does not exist, please make team first, add players then look at the list.\n");
        }
    }


    public static void menuteamwinranking() {




        /*HashMap<Double, ArrayList<String>> ReverseMap = new HashMap<>();
        double ratio = 0;
        if (!Data.teams.isEmpty()) {
            for (String teamnames : Data.teams.keySet()) {
                int[] teamstats = Data.teams.get(teamnames);
                int win = teamstats[1];
                int loss = teamstats[2];
                if (loss != 0) {
                    double ratio = (double) win / loss;
                    ReverseMap.put(ratio, teamnames);
                }
                else{
                    double ratio = 100;
                    ReverseMap.put(ratio, teamnames);
                }
            }
            List<Double> sortedKeys = new ArrayList<>(ReverseMap.keySet());
            sortedKeys.sort(Double::compareTo);
            System.out.println("Here is the ranking of all the teams with their stats:\n");
            System.out.println(HEADERSTATS);
            System.out.println(TEAM_SEPERATE);
            int x = sortedKeys.size();
            for (Double num : sortedKeys){
                System.out.printf(TEAM_FORMAT, x, ReverseMap.get(num), Data.teams.get(ReverseMap.get(num))[1], Data.teams.get(ReverseMap.get(num))[2], num);
                System.out.println("\n");
                x -= 1;
            }
        } else {
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }*/

    }

    public static void menuhighestscoringteam(){
        HashMap<String, Integer> team_points = new HashMap<>();
        ArrayList<String> teams_descending = new ArrayList<>();
        ArrayList<Integer> total_points = new ArrayList<>();
        ArrayList<Integer> total_points_descending = new ArrayList<>();
        if (!Data.teamplayers.isEmpty()){
            for (String teams: Data.teamplayers.keySet()){
                int points = 0;
                HashMap<String, int[]> hashplayer = Data.teamplayers.get(teams);
                for (String players: hashplayer.keySet()){
                    int [] playerstats = hashplayer.get(players);
                    points += ((2*playerstats[1]) + (3*playerstats[2]) + playerstats[3]);
                    total_points.add(points);
                }
                team_points.put(teams, points);
            }
            total_points.sort(Integer::compareTo);
            for (int i = (total_points.size() - 1); i >= 0; i--) {
                total_points_descending.add(total_points.get(i));
            }
            for (int i = 0; i < team_points.size(); i++) {
                for (String teams: team_points.keySet()) {
                    if (team_points.get(teams) == total_points_descending.get(i) && !teams_descending.contains(teams)) {
                        teams_descending.add(teams);
                    }
                }
            }
            System.out.println("Here is the ranking of all the teams with their points:\n");
            System.out.println(HEADERTEAMPOINT);
            System.out.println(TEAMPOINT_SEPERATE);
            for(int x = 0; x < teams_descending.size(); x++){
                System.out.printf(TEAMPOINTFORMAT, x+1, teams_descending.get(x), total_points_descending.get(x));
                System.out.println("\n");
            }
        }
        else{
            System.out.println("**There are currently no teams with players in the system, please go back to the menu and add them**");
        }

    }

    public static void menuplayerposition() {
    }
    public static void menunumofplayers() {
    }
    public static void menutop5scoringplayers(){
    }
    public static void menuplayeragecategory(){
    }
}