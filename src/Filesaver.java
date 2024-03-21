import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */

public class Filesaver{

    public static boolean save(File file, Data data) {
        try(FileWriter fw = new FileWriter(file)){
            fw.write("Teams\n");
            for(Team team : data.getallteams().values()) {
                fw.write(String.format("%s,%s,%s,%s%n", team.getTeamName(),team.getTeamTies(),team.getTeamWins(),team.getTeamLosses()));
            }
            fw.flush();
            fw.write("Players\n");
            for (HashMap<String, Player> playerMap : data.getteamplayers().values()){
                for (Player player : playerMap.values()) {
                    fw.write(String.format("%s,%s,%s,%s,%s,%s%n", player.getPlayerTeamName(), player.getPlayerName(), player.getPlayerAge(),player.getPlayerTwoPointers(),player.getPlayerThreePointers(),player.getPlayerFreeThrows()));
                }
            }
            fw.flush();
        } catch (IOException ioe){
            return false;
        }
        return true;
    }
}
