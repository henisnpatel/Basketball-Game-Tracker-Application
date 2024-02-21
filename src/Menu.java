import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Scanner;
import java.util.ArrayList;
public class Menu {

    private static final Scanner scanner = new Scanner(System.in);


    public static final ArrayList<String> menuoptions = new ArrayList<>();

    static {
        menuoptions.add("Exit");
        menuoptions.add("Would you like to add a game");
        menuoptions.add("Would you like to add a team to the roster");
        menuoptions.add("Would you like to see the team with the most wins");
        menuoptions.add("Would you like to see a list of the teams");
        menuoptions.add("Would you like to see a list of the players in a team");
        menuoptions.add("Would you like to seee a team's stats");
        menuoptions.add("Would you like to see the stats of a previous game");
        menuoptions.add("Exit");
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


/*
overall layout idea
--would oyu like to add a team to the roster
sub options:
        --name player, and some extra details
--would you like to add a player to a team
sub options:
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
