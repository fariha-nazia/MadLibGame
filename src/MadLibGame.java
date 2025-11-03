/*
* Mad Lib Game
* will give a story with some blank places
* user will fill the blank
* */

import java.util.Scanner;
public class MadLibGame {
    public static void main(String[] args) {
// step 1: Build a Scanner for take input for user.
    Scanner scan = new Scanner(System.in);

/*
* step 2: declare all the variables
* in this case variable are
* ---- adjective
* ---- noun
* ---- verb
* and they are all string type.
* */
        String adjective1; // describing something like cheap, expensive, fast slow
        String noun1;
        String adjective2;
        String verb1; // doing something like sleep, run, swim
        String adjective3;

/* step 4: once you prep the structure of the story you will take user input*/
        System.out.print("Enter an adjective (Describing something example cheap, expensive, fast slow): ");
        adjective1 = scan.nextLine();

        System.out.print("Enter a noun: ");
        noun1 = scan.nextLine();

        System.out.print("Enter another adjective: ");
        adjective2 = scan.nextLine();

        System.out.print("Enter a verb (Ends with -ing): ");
        verb1 = scan.nextLine();

        System.out.print("Enter another adjective: ");
        adjective3 = scan.nextLine();
/*
* step 3: creating the output of the story
* -- in this story there will be 4 lines
* */
        System.out.println("Today i went to a " + adjective1 + " Zoo.");
        System.out.println("In an exhibit, I saw a " + noun1 + ".");
        System.out.println(noun1 + " was " + adjective2 + " and " + verb1 + "!");
        System.out.println("I was " + adjective3 + "!");



    scan.close();

    }
}