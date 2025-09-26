//Name: Muhammad hasnat   ID: 117413193   
//This program shows how you can find out the numbers that are Armstrong within the range that you provide.

import java.util.Scanner;

public class ArmstrongNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the lower limit: ");
        int lowerLimit = scanner.nextInt();
        System.out.print("Enter the upper limit: ");
        int upperLimit = scanner.nextInt();
        System.out.print("The Armstrong numbers between " + lowerLimit + " and " + upperLimit + " are: ");

        for (int num = lowerLimit; num>=lowerLimit && num <= upperLimit; num++) {
            int sum = 0;
            int tempNum = num;
            int digits = String.valueOf(num).length();
            while (tempNum > 0) {
                int digit = tempNum % 10;              
                sum += Math.pow(digit, digits);      
                tempNum /= 10;                           
            }

            if (sum == num) {
                System.out.print(num + " ");
            }
        }

        scanner.close();
    }
}
