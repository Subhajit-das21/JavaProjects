package Projecttt;

import java.util.Scanner;

public class weight_conversion {
    public static void main(String[] args){
        Scanner option = new Scanner(System.in);
        Scanner weight = new Scanner(System.in);

        System.out.println("1. convert kgs to lbs" + "\n" +  "2. convert lbs to kgs");

        int num;
        double weight_kgs;
        double weight_lbs;

        System.out.print("Enter a choice: ");
        num = option.nextInt();

        if(num == 1){
            System.out.print("Enter the weight in kgs: ");
            weight_kgs = weight.nextDouble();

            weight_lbs = weight_kgs * 2.20462;

            System.out.printf("The converted weight is %.2f lbs%n", weight_lbs);
        } else if (num == 2) {
            System.out.print("Enter the weight in lbs: ");
            weight_lbs = weight.nextDouble();

            weight_kgs = weight_lbs * 0.453592;
            System.out.printf("The converted weight is %.2f lbs%n", weight_kgs);

        }

    }
}
