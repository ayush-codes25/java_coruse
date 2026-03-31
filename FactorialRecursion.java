import java.util.Scanner;
public class FactorialRecursion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int num = input.nextInt();
        FactorialRecursion fac = new FactorialRecursion();
        long fact = fac.factorial(num);
        System.out.print("The factorial of your number is: " + fact);

    
    }

    public long factorial(int n) {
        if (n == 1) {
            return 1;
        }
        return n * factorial(n-1);
    }
}
