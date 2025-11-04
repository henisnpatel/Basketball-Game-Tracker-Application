
//some little tweaks /**
/**
 * Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: April 11, 2024
 * Tutorial: 04
 */
 //thers also a team compatorator

import java.io.File;

/**
 * Runs the entire menu file to show the user menu options
 */
public class Main {
    public static void main(String[] args){
        if (args.length > 2){//command line arguments that can be used in the terminals
            System.err.println("Expected one command line argument for filename to load from");
        }
        if (args.length == 1){//only works if the length of the args is 1 because only one command line argument
            String filename = args[0];
            File file = new File(args[0]);
            if (!file.exists() || !file.canRead()){
                System.err.printf("Cannot load from the file %s", filename);
                System.exit(1);
            }
            Menu.displaymenu(file);
        }else {
            Menu.displaymenu(null);//otherwise returns null
        }
    }
}
