package LEC4_Exercise;
import java.util.Scanner;
public class FindtheMaximumofThreeNumbers {
    public static void main (String args[]) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("First int number: ");
        int a = scanner.nextInt();
        
        System.out.print("Second int number: ");
        int b = scanner.nextInt();
        
        System.out.print("Third int number: ");
        int c = scanner.nextInt();
        
        if (a>b&&a>c) {
            System.out.println("The largest number is " + a);
        } else if (b>a&&b>c) {
            System.out.println("The largest number is " + b);
        } else {
            System.out.println("The largest number is " + c);
        }
    }
}
