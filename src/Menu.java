import java.util.Scanner;
import java.util.ArrayList;
public class Menu {

    private static final Scanner scanner = new Scanner(System.in);


    private static final ArrayList<String> menuoptions = new ArrayList<>();
    static{
        menuoptions.add("Exit");
        menuoptions.add("Exit");
        menuoptions.add("Exit");
        menuoptions.add("Exit");
        menuoptions.add("Exit");
        menuoptions.add("Exit");
        menuoptions.add("Exit");
        menuoptions.add("Exit");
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

    private static void menuloop() {

    }
}
