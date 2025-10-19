import java.unit.scanner;
import java.util.Scanner;
public class MiniApp {
     public static void main(String[]args){

        Scanner scanner = new Scanner (System.in);

        System.out.println("Hello! Welcome to the Mini CLI App");

        System.out.println("Select an operation;");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("Enter your choice (1-4):");
        int choice = scanner.nextInt();

        System.out.println("Enter first number:");
        int num1 = scanner.nextInt();

        System.out.println("Enter second number");
        int num2 = scanner.nextInt();

        int result;
        switch (select) {
            case 1:
                result = num1 num2
                System.out.println("Result: " +result);
                
                break;
                case 2:
                result = num1 - num2;
                System.out.println("Result:" +result);

                break;
                case 3:
                result = num1* num2;
                System.out.println("Result: "+ result);
                break;

                case 4:
                if (num1 ! = 0) {
                    System.out.println("Result: " + (num1/ num2));
                
                }else {
                    System.out.println("Error: Cannot divide by zero.");

                }
                break;
                default:
                System.out.println("Invalid choice. Please try again.");
            }
        }
scanner.close
    }
}