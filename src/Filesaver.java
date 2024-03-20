import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */

public class Filesaver{

    public static boolean save(File file, Data data) {
        try(FileWriter fw = new FileWriter(file)){
            fw.write("Players\n");
            for(String team : data.teams) {
                fw.write();
            }
        } catch (IOException ioe){
            return false;
        }
    }
}