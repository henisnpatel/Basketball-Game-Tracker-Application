import java.io.*;
import java.util.Scanner;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */

/**
 * used in loading the data from the file basically reading the data stored in the file
 */
public class Fileloader {

    public static Data load(File file) {
        Data data = new Data();//new instance of object

        try (Scanner sc = new Scanner(file)) {//scanner used for reading
            String line = sc.nextLine();
            if (!line.equals("Teams")) {//if first header is not found catches error
                System.err.println("Could not find Teams header!");
                return null;
            }
            boolean found_players = false;//used for checking for the player header
            while (sc.hasNextLine()) {//loops until the team data is stored
                line = sc.nextLine();
                if (line.equals("Players")) {
                    found_players = true;//breaks the loop when player header is found
                    break;
                }
                String[] parts = line.split(",");
                if (parts.length != 4){//catches error for length not being what it is supposed to be
                    System.err.println("Teams entry was not the right length!");
                    return null;
                } else {
                    String teamname = parts[0];//gets the team data out and stores in individual variable to add the object to the list
                    int teamties = Integer.parseInt(parts[1]);
                    int teamwins = Integer.parseInt(parts[2]);
                    int teamlosses = Integer.parseInt(parts[3]);
                    data.storeteamdata(teamname, teamties, teamwins, teamlosses);//stores team
                }
            }
            if(!found_players){
                System.err.println("Could not find Players header!");//catches error
                return null;
            }
            while (sc.hasNextLine()) {
                line = sc.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    String teamname = parts[0];//gets the team data out and stores in individual variable to add the object to the list
                    String playername = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    int two_pointers = Integer.parseInt(parts[3]);
                    int three_pointers = Integer.parseInt(parts[4]);
                    int freethrows = Integer.parseInt(parts[5]);
                    data.storeplayerinteam(teamname, playername, age, two_pointers, three_pointers, freethrows);//stores player
                }else {
                    System.err.println("Players entry was not the right length!");//catches error
                    return null;
                }
            }
        } catch (IOException ioe) {
            System.err.println("Exception occurred while reading file!");//catches error
            return null;
        }
        return data;
    }

}