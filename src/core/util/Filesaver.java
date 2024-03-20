package core.util;
import core.Data;
import core.objects.Team;
import java.io.*;
import java.util.ArrayList;
import java.util.List;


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