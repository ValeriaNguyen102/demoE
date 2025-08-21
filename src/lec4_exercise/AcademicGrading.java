package LEC4_Exercise;
import java.util.Scanner;
public class AcademicGrading {
    public static void main (String args[]) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter average: ");
        double avr = scanner.nextDouble();
        
        if (avr<=5.0) {
            System.out.println("Fail");
        } else if (avr>=5.0&&avr<=6.4) {
            System.out.println("Average");
        } else if (avr>=6.5&&avr<=7.9) {
            System.out.println(" Fair");
        } else if(avr>=8.0&&avr<=8.9) {
            System.out.println("Good");
        } else if(avr>=9.0&&avr<=10) {
            System.out.println("Excellent");
        }
    }
}
