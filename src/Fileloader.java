import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */

public class Fileloader {

    public static Data load(File file) {
        Data data = new Data();

        try (Scanner sc = new Scanner(file)) {
            String line = sc.nextLine();
            if (!line.equals("Teams")) {
                System.err.println("Could not find Teams header!");
                return null;
            }
            boolean found_players = false;
            while (sc.hasNextLine()) {
                line = sc.nextLine();
                if (line.equals("Players")) {
                    found_players = true;
                    break;
                }
                String[] parts = line.split(",");
                if (parts.length != 4){
                    System.err.println("Teams entry was not the right length!");
                    return null;
                } else {
                    String teamname = parts[0];
                    int teamties = Integer.parseInt(parts[1]);
                    int teamwins = Integer.parseInt(parts[2]);
                    int teamlosses = Integer.parseInt(parts[3]);
                    data.storeteamdata(teamname, teamties, teamwins, teamlosses);
                }
            }
            if(!found_players){
                System.err.println("Could not find Players header!");
                return null;
            }
            while (sc.hasNextLine()) {
                line = sc.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 6) {
                    String teamname = parts[0];
                    String playername = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    int two_pointers = Integer.parseInt(parts[3]);
                    int three_pointers = Integer.parseInt(parts[4]);
                    int freethrows = Integer.parseInt(parts[5]);
                    data.storeplayerinteam(teamname, playername, age, two_pointers, three_pointers, freethrows);
                }else {
                    System.err.println("Players entry was not the right length!");
                    return null;
                }
            }
        } catch (IOException ioe) {
            System.err.println("Exception occurred while reading file!");
            return null;
        }
        return data;
    }

}