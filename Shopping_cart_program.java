package Projecttt;

import java.util.Scanner;

public class Shopping_cart_program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 🛒 Ask user what they want to buy
        System.out.print("What item would you like to buy? : ");
        String item = scanner.nextLine();

        // 💰 Ask for price per item
        System.out.print("What is the price for each? : ");
        double price = scanner.nextDouble();

        // 🔢 Ask how many units
        System.out.print("How many would you like? : ");
        int qty = scanner.nextInt();

        // 🧮 Calculate total cost
        double total = qty * price;

        // 📤 Output purchase summary
        System.out.println("\n🧾 Purchase Summary:");
        System.out.println("You have bought " + qty + " " + item + "(s)");
        System.out.printf("Your total is ₹%.2f\n", total); // %.2f = 2 decimal places

        scanner.close(); // ✅ Always close your scanner
    }
}
