//some little tweaks /**
 /** Name: Henis Patel, Jashan Bhinder, Rehan Ahmed
 * Date: March 21st, 2024
 * Tutorial: 04
 */
 //thers alsoa team compatorator n

import java.io.File;

/**
 * Runs the entire menu file to show the user menu options
 */
public class Main {
    public static void main(String[] args){
        if (args.length > 2){
            System.err.println("Expected one command line argument for filename to load from");
        }
        if (args.length == 1){
            String filename = args[0];
            File file = new File(args[0]);
            if (!file.exists() || !file.canRead()){
                System.err.printf("Cannot load from the file %s", filename);
                System.exit(1);
            }
            Menu.displaymenu(file);
        }else {
            Menu.displaymenu(null);
        }
    }
}
