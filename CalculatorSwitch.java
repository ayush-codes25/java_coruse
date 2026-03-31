import java.util.Scanner;
public class CalculatorSwitch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("What you want to perform\n1)Addition\t2)Subtraction\t3)Multiplication\t4)Division");
        System.out.print("Enter your choice: ");
        int choice = input.nextInt();
        System.out.print("Enter 1st number: ");
        int num1 = input.nextInt();
        System.out.print("Enter 2nd number: ");
        int num2 = input.nextInt();

        int output = switch (choice) {
            case 1 -> num1 + num2;
            case 2 -> num1 - num2;
            case 3 -> num1 * num2;
            case 4 -> num1 / num2;
            
            default -> 0;
        };
        System.out.println(output);
    }
}