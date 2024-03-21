import java.io.*;
import java.util.HashMap;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */

public class Filesaver{

    /**
     *
     * @param file retrieves the file from the user to be used in saving new data to that file
     * @param data gets the data object from the data class to be used in getting all the team and player object data
     * @return true or false whether the data could be saved to file or not
     */
    public static boolean save(File file, Data data) {//file saver comment
        try(FileWriter fw = new FileWriter(file)){
            fw.write("Teams\n");//header
            for(Team team : data.getallteams().values()) {//looping through the team hashmap to get the team objects
                fw.write(String.format("%s,%s,%s,%s%n", team.getName(),team.getTeamTies(),team.getTeamWins(),team.getTeamLosses()));//writing to file
            }
            fw.flush();
            fw.write("Players\n");//header
            for (HashMap<String, Player> playerMap : data.getteamplayers().values()){//looping through the teamplayer hashmap to get the player objects
                for (Player player : playerMap.values()) {
                    fw.write(String.format("%s,%s,%s,%s,%s,%s%n", player.getPlayerTeamName(), player.getName(), player.getPlayerAge(),player.getPlayerTwoPointers(),player.getPlayerThreePointers(),player.getPlayerFreeThrows()));
                }
            }
            fw.flush();
        } catch (IOException ioe){
            return false;
        }
        return true;//this is if its true n
    }
}
