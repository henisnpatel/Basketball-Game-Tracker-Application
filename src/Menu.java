import java.util.HashMap;
import java.util.List;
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
    private static final String PLAYER_HEADER = String.format(PLAYER_FORMAT, "Playername", "Age", "2Pointers", "3Pointers", "Freethrows", "Ballposs");
    private static String PLAYER_SEP = "";
    static {
        for (int i = 0; i<PLAYER_HEADER.length(); i++){
            PLAYER_SEP += "-";
        }
    }
    private static final String TEAM_FORMAT = "%-10s\t%-6s\t%-4s\t%-6s";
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
    private static final ArrayList<String> menuoptions = new ArrayList<>();

    static {
        menuoptions.add("Exit");
        menuoptions.add("Add a basketball team");
        menuoptions.add("Add a player for the team roster");
        menuoptions.add("Remove a player from a team");
        menuoptions.add("View list of the teams");
        menuoptions.add("View list of the players in a team");
        menuoptions.add("Summation of all the League's Stats");
        menuoptions.add("Whats the ranking of the teams based on win percentage");
        menuoptions.add("View the team with the most scoring players");
        menuoptions.add("Whats the ranking of the most scoring players");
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
                case 5 -> menuremoveplayer();
                case 6 -> menusumofallstatsoftheleague();
                case 7 -> menuteamwinpercent();
                case 8 -> menuhighestscoringteam();
                case 9 -> menumostscoringplayers();
                case 10 -> menuplayeragecategory();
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
            System.out.println("How games has this team tied:");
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
        int player2pointers;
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
                success = Data.storeplayerinteam(teamname, playername, playerage, player2pointers, player3pointers, playerfreethrows, playerballpossesion);
                if (!success) {
                    System.out.println("Player already exists in the system. Try Again.\n");
                }
            } while (!success);
            System.out.println("Stored player in specified team\n");
        } else {
            System.out.println("Team does not exist. Please make team first then try again.");
        }
    }
    public static void menusumofallstatsoftheleague(){
        int points = 0;
        int numofteams = 0;
        int numofplayers = 0;
        int numofwins = 0;
        int numofties = 0;
        int numofloss = 0;
        for (String teamnames : Data.teams.keySet()){
            numofteams += 1;
            numofwins += Data.teams.get(teamnames)[1];
            numofties += Data.teams.get(teamnames)[0];
            numofloss += Data.teams.get(teamnames)[2];
        }
        for (String teamnamer : Data.teamplayers.keySet()){
            for(String playername: Data.teamplayers.get(teamnamer).keySet()){
                numofplayers += 1;
                int [] playerstats = Data.teamplayers.get(teamnamer).get(playername);
                points += ((2*playerstats[1]) + (3*playerstats[2]) + playerstats[3]);
            }
        }
        System.out.println("Here is the culmanation of all the League's Stats");
        System.out.println(LEAGUEPOINT);
        System.out.println(LEAGUE_SEPERATE);
        System.out.printf(LEAGUEFORMAT, numofteams, numofplayers, numofwins, numofloss, numofties, points);
        System.out.println("\n");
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

    public static void menuteamwinpercent() {
        HashMap<Double, ArrayList<String>> ReverseMap = new HashMap<>();
        //HashMap<String, int[]>
        double ratio;
        if (!Data.teams.isEmpty()) {
            for (String teamnames : Data.teams.keySet()) {
                int[] teamstats = Data.teams.get(teamnames);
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
            System.out.println("Here is the ranking of all the teams with their win ratios:\n");
            System.out.println(HEADERSTATS);
            System.out.println(TEAM_SEPERATE);
            for (int x = (sortedKeys.size()); x > 0; x--){
                Double doublenum = sortedKeys.get(x - 1);
                for (String team : ReverseMap.get(doublenum)){
                    int[] finalstatslist = Data.teams.get(team);
                    int gamesplayed = finalstatslist[1] + finalstatslist[0] + finalstatslist[2];
                    System.out.printf(TEAMSTATS_FORMAT, (sortedKeys.size()+1) - x, team, finalstatslist[1], gamesplayed, doublenum);
                    System.out.println("\n");
                }
            }
        } else {
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }



    public static void menuhighestscoringteam(){
//        if (!Data.teams.isEmpty()){
//            if (!Data.teamplayers.isEmpty()){
//                HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
//                for (String teamname : Data.teamplayers.keySet()){
//                    int points = 0;
//                    for (String playername : (Data.teamplayers.get(teamname)).keySet()){
//                        int[] statlist = (Data.teamplayers.get(teamname)).get(playername);
//                        points += (2 * statlist[1]) + (3 * statlist[2]) + statlist[3];
//                    }
//                    ArrayList<String> teamList;
//                    if (ReversePlayerMap.containsKey(points)){
//                        teamList = ReversePlayerMap.get(points);
//                    } else {
//                        teamList = new ArrayList<>();
//                    }
//                    teamList.add(teamname);
//                    ReversePlayerMap.put(points, teamList);
//                }
//                List<Integer> sortedKeys = new ArrayList<>(ReversePlayerMap.keySet());
//                sortedKeys.sort(Integer::compareTo);
//                System.out.println("Here is the ranking of all the players according to their points:\n");
//                System.out.println(HEADERTEAMPOINT);
//                System.out.println(TEAMPOINT_SEPERATE);
//                for (int x = (sortedKeys.size()); x > 0; x--){
//                    Integer Integernum = sortedKeys.get(x - 1);
//                    for (String team : ReversePlayerMap.get(Integernum)){
//                        System.out.printf(TEAMPOINTFORMAT, (sortedKeys.size()+1) - x, team, Integernum);
//                        System.out.println("\n");
//                    }
//                }
//            }else{
//                System.out.println("**There are currently no players in the system, please go back to the menu to add some**");
//            }
//        } else{
//            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
//        }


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

    public static void menumostscoringplayers(){ // ****IMPORTANT**** have not accounted for two teams with players of the same name etc
        if (!Data.teams.isEmpty()){
            if (!Data.teamplayers.isEmpty()){
                HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
                /*
                in a hashmap, everything is unordered
                Teams : Value -> Value: Teams
                Value : ArrayList<playernames>
                80: [player1]
                80: [player1,player2]
                40: [player3]
                60: [player4]
                40-60-80
                 */
                for (String teamname : Data.teamplayers.keySet()){
                    for (String playername : (Data.teamplayers.get(teamname)).keySet()){
                        int[] statlist = (Data.teamplayers.get(teamname)).get(playername);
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
                System.out.println("Here is the ranking of all the players according to their points:\n");
                System.out.println(HEADERPOINT);
                System.out.println(POINT_SEPERATE);
                for (int x = (sortedKeys.size()); x > 0; x--){
                    Integer Integernum = sortedKeys.get(x - 1);
                    for (String player : ReversePlayerMap.get(Integernum)){
                        System.out.printf(PLAYERPOINTFORMAT, (sortedKeys.size()+1) - x, player, Integernum);
                        System.out.println("\n");
                    }
                }
            }else{
                System.out.println("**There are currently no players in the system, please go back to the menu to add some**");
            }
        } else{
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }
    public static void menuplayeragecategory(){
        if (!Data.teams.isEmpty()){
            if (!Data.teamplayers.isEmpty()){
                HashMap<Integer, ArrayList<String>> ReversePlayerMap = new HashMap<>();
                for (String teamname : Data.teamplayers.keySet()){
                    for (String playername : (Data.teamplayers.get(teamname)).keySet()){
                        int[] statlist = (Data.teamplayers.get(teamname)).get(playername);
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
                System.out.println("Here is the ranking of all the players according to their ages\n");
                System.out.println(HEADERAGE);
                System.out.println(AGE_SEPERATE);
                for (int x = (sortedKeys.size()); x > 0; x--){
                    Integer Integernum = sortedKeys.get(x - 1);
                    for (String ager : ReversePlayerMap.get(Integernum)){
                        System.out.printf(AGEFORMAT, (sortedKeys.size()+1) - x, ager, Integernum);
                        System.out.println("\n");
                    }
                }
            }else{
                System.out.println("**There are currently no players in the system, please go back to the menu to add some**");
            }
        } else{
            System.out.println("**There are currently no teams in the system, please go back to the menu to add some**");
        }
    }
} // ****IMPORTANT**** have not accounted for two teams with players of the same name etc



