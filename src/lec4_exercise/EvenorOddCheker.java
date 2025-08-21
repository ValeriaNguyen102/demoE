package LEC4_Exercise;

import java.util.Scanner;

public class EvenorOddCheker {
    public static void main(String args[]) {
        Scanner scanner = new Scanner (System.in);
        
        System.out.print("Enter a int number: ");
        int number = scanner.nextInt();
        
        if (number % 2 == 0) {
            System.out.print(number + "is an odd number.");
        }
    }
}
