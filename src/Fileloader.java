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


    /*public static Data L(File file) {
        ArrayList<String> TeamNames = new ArrayList<>();
        ArrayList<String[]> PlayerNames = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new java.io.FileReader(file));) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    String[] FullLine = line.split(" ");
                    List<String> filteredWords = new ArrayList<>();
                    for (String word : FullLine) {
                        String trimmedWord = word.trim();//if the values have more than one space between them this make sures there is no value like ' ' in the list
                        if (!trimmedWord.isEmpty()) {
                            filteredWords.add(trimmedWord);
                        }
                    }
                    String[] FileData = filteredWords.toArray(new String[0]);
                    if (FileData.length != 4 || FileData.length != 7) {
                        throw new IllegalArgumentException("Invalid length of data: Must be the length of 4 or 7");
                    }
                    if (FileData.length == 4) {//teams
                        String teamname = FileData[0];
                        if (!(teamname.matches("^[a-zA-Z]+$"))) {//this line is a special type of syntax that sees if the letters are a-z and A-Z another version of this would be like "^[1-9][0-9]$" which checks 1-99
                            throw new IllegalArgumentException("Invalid TeamName: contains non-alphabetical letters or does not contain first and last name");
                        }
                        if (TeamNames.contains(teamname)) {
                            throw new IllegalArgumentException("core.objects.Team name already exists: No duplicate teams allowed");
                        }
                        TeamNames.add(teamname);
                        int wins = Integer.parseInt(FileData[1]);
                        int losses = Integer.parseInt(FileData[2]);
                        int ties = Integer.parseInt(FileData[3]);
                        if (wins < 0 || losses < 0 || ties < 0) {
                            throw new IllegalArgumentException("core.objects.Team Stats cannot have values less than zero");
                        }
                        //this is where you add the team object to the core.Data list
                    }
                    if (FileData.length == 7) {//players
                        String playerfirstname = FileData[0];
                        String playerlastname = FileData[1];
                        if (!(playerfirstname.matches("^[a-zA-Z]+$") && playerlastname.matches("^[a-zA-Z]+$"))) {//this line is a special type of syntax that sees if the letters are a-z and A-Z another version of this would be like "^[1-9][0-9]$" which checks 1-99
                            throw new IllegalArgumentException("Invalid PlayerName: contains non-alphabetical letters or does not contain first and last name");
                        }
                        for (String[] fullname : PlayerNames) {
                            if (playerfirstname.equals(fullname[0]) && playerlastname.equals(fullname[1])) {
                                throw new IllegalArgumentException("core.objects.Player already exists: No duplicate players allowed");
                            }
                        }
                        PlayerNames.add(new String[]{playerfirstname, playerlastname});
                        String FullPlayerName = playerfirstname + " " + playerlastname;
                        String playerteam = FileData[2];
                        if (!(TeamNames.contains(playerteam))) {
                            throw new IllegalArgumentException("core.objects.Player is in a non-existant team");
                        }
                        int Age = Integer.parseInt(FileData[3]);
                        if (Age > 100) {
                            throw new IllegalArgumentException("core.objects.Player age cannot be over the age of 100 (they are probably retired)");
                        }
                        int TwoPoints = Integer.parseInt(FileData[4]);
                        int ThreePoints = Integer.parseInt(FileData[5]);
                        int FreeThrows = Integer.parseInt(FileData[6]);
                        if (Age < 0 || TwoPoints < 0 || ThreePoints < 0 || FreeThrows < 0) {
                            throw new IllegalArgumentException("core.objects.Player Stats cannot have values less than zero");
                        }

                        //this is where you add the player object to core.Data

                    }
                } catch (NumberFormatException e) {
                    throw new NumberFormatException("Invalid DataFormat: core.objects.Player Stats and core.objects.Team Stats cannot contain a non-integer value");
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(new IOException("File not found: " + file));
        }
        return null;
    }*/


}



















/*
this is what a csv file is
Name,Age,Occupation
John Doe,28,Software Developer
Jane Smith,32,Graphic Designer
Emily Johnson,22,core.Data Analyst
the name age occupation thing is a header




teamstats:
teamname, ties, wins, losses
playerstats:
first name, last name, teamname, age, 2-pointers, 3-pointers, free-throws

file eists
player or team data is not length of 4 or 7 ("Invalid length of data: Must be the length of 4 or 7")/////
playername has numbers or symbols in it "Invalid name (contains numbers or symbols)"/////
playername already exists "core.objects.Player already exists: No duplicate players allowed"
playerstats (teamname,age,two-pointers,three-pointers,free-throws)
playerstats does not have a teamname that exists "core.objects.Player is in a non-existant team:
playerstats has non-integer value "Invalid DataFormat: player stats contain a non-integer value"
playerstats has a value less than zero "core.objects.Player Stats can't have values less than zero"
playerage is more than a 100 "core.objects.Player age can't be over the age of 100 (they're probably retired)"
teamname already exists "core.objects.Team name already exists: No duplicate teams allowed"
teamstats(wins,losses,ties)
teamstats has non-integer value "Invalid DataFormat: team stats contain a non-integer value"
teamstats can't be less than zero "core.objects.Team Stats can't have values less than zero"

TeamName,Wins,Losses,Ties
miami 3 4 5
lakers 4 5 6
FirstName,LastName,TeanName,Age,Two-Pointers,Three-Pointers,Free-Throws
navrose chahil miami 19 0 0 0
rehan ahmed lakers 19 10 10 10
jashan bhinder lakers 19 20 20 20

players team does not exist
not four values for teamstats
not seven values for playerstats


           try {
                map_size = Integer.parseInt(Line1);
            }
            catch (NumberFormatException e) {
                throw new NumberFormatException("Invalid file format: Missing map size.");
            }

            if (x_y_cords.contains(current_cords)) {
            throw new IllegalArgumentException("Wrong input file! the position is filled with another item!");
            }

 */
