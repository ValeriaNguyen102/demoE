package LEC4_Exercise;
import java.util.Scanner;
public class SimpleCalculator {
    public static void main (String args[]) {
        Scanner scanner = new Scanner(System.in);
    
        System.out.print("First number : ");
        int num1 = scanner.nextInt();
    
        System.out.print("Second number : ");
        int num2 = scanner.nextInt();
    
        System.out.print("Operator(+,-,*,/) : ");
        char op = scanner.next().charAt(0);
        
        switch (op) {
            case '+' : 
                System.out.print(num1 + "+" + num2 + " = " + (num1+num2));
                break;
            case '-' : 
                System.out.print(num1 + "-" + num2 + " = " + (num1-num2));
                break;
            case '*' : 
                System.out.print(num1 + "*" + num2 + " = " + (num1*num2));
                break;
            case '/' : 
                if (num2!=0) {
                    System.out.print(num1 + "/" + num2 + " = " + (num1/num2));
                } else {
                    System.out.print("Error.");
                }
                break;
        }
    }
}
