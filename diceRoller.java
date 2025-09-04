package Projecttt;
import java.util.Random;
import java.util.Scanner;

class Roll{
    int rollNum;
    int total;
    Random random;
    Roll(){
        this.total = 0;
        this.random = new Random();
    }

    void RollDice(){
        rollNum = random.nextInt(1,7);
        total += rollNum;
        printDice(rollNum);
        System.out.println("🎲 You rolled: " + rollNum);
    }
    void showScore(){
        System.out.println("👉 Your final total score is: " + total);
    }
    void printDice(int num){
        switch (num){
            case 1:
                System.out.println("+-------+");
                System.out.println("|       |");
                System.out.println("|   *   |");
                System.out.println("|       |");
                System.out.println("+-------+");
                break;
            case 2:
                System.out.println("+-------+");
                System.out.println("| *     |");
                System.out.println("|       |");
                System.out.println("|     * |");
                System.out.println("+-------+");
                break;
            case 3:
                System.out.println("+-------+");
                System.out.println("| *     |");
                System.out.println("|   *   |");
                System.out.println("|     * |");
                System.out.println("+-------+");
                break;
            case 4:
                System.out.println("+-------+");
                System.out.println("| *   * |");
                System.out.println("|       |");
                System.out.println("| *   * |");
                System.out.println("+-------+");
                break;
            case 5:
                System.out.println("+-------+");
                System.out.println("| *   * |");
                System.out.println("|   *   |");
                System.out.println("| *   * |");
                System.out.println("+-------+");
                break;
            case 6:
                System.out.println("+-------+");
                System.out.println("| *   * |");
                System.out.println("| *   * |");
                System.out.println("| *   * |");
                System.out.println("+-------+");
                break;

        }
    }
}

public class diceRoller {
    public static void main(String[] args){
        Roll player = new Roll();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n--- Dice Roller Menu ---");
            System.out.println("1. Roll Dice");
            System.out.println("2. Show Score");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                player.RollDice();
            } else if (choice == 2) {
                player.showScore();
            } else if (choice == 3) {
                System.out.println("Thanks for playing!");
                break;
            } else {
                System.out.println("Invalid choice, try again!");
            }
        }

        sc.close();
    }
}
