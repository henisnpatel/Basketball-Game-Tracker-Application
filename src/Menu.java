import java.util.Scanner;
import java.util.ArrayList;
public class Menu {

    private static final Scanner scanner = new Scanner(System.in);


    private static final ArrayList<String> menuoptions = new ArrayList<>();
    static{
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
