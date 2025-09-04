package Projecttt;//   | 🔤 Part of Speech     | 📌 Example Prompt             | 🧠 Purpose in Story                          |
//   | --------------------- | ----------------------------- | -------------------------------------------- |
//   | `noun`                | "Enter a noun"                | Person, place, or thing (`dog`, `spaceship`) |
//   | `verb`                | "Enter a verb ending in -ing" | Action (`dancing`, `running`)                |
//   | `adjective`           | "Enter an adjective"          | Describes something (`crazy`, `spooky`)      |
//   | `adverb` (optional)   | "Enter an adverb"             | Describes action (`quickly`, `loudly`)       |
//   | `name`                | "Enter a name"                | Adds personalization                         |
//   | `place`               | "Enter a place"               | Makes story fun (`Mars`, `jungle`)           |
//   | `number`              | "Enter a number"              | Adds randomness                              |
//   | `food/object/emotion` | Custom prompts                | Makes it funny or silly                      |

/* 🕹️ What is Mad Libs?
  It's a word game where players fill in the blanks in a story with random words to create something funny or absurd. */

import java.util.Scanner;

public class MAD_LIBS_GAME {
    public static void main(String[] ags){

        Scanner scanner = new Scanner(System.in);


        // 🧠 Collect user inputs
        System.out.print("Enter a name: ");
        String name = scanner.nextLine();

        System.out.print("Enter a place: ");
        String place = scanner.nextLine();

        System.out.print("Enter an adjective (description): ");
        String adjective = scanner.nextLine();

        System.out.print("Enter a noun (animal or person): ");
        String noun = scanner.nextLine();

        System.out.print("Enter a verb ending with -ing: ");
        String verbIng = scanner.nextLine();

        System.out.print("Enter a food item: ");
        String food = scanner.nextLine();

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // 📖 Create the story
        System.out.println("\n📝 Here's your MAD LIBS story!");
        System.out.println("One day, " + name + " went to " + place + ".");
        System.out.println("It was a very " + adjective + " day, and " + name + " saw a giant " + noun + ".");
        System.out.println("Without thinking, " + name + " started " + verbIng + " with it.");
        System.out.println("After " + number + " minutes, they sat down and ate some " + food + ".");
        System.out.println("It was the best adventure ever!");

        scanner.close();

    }
}
