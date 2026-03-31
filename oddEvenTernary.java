import java.util.Scanner;

public class oddEvenTernary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        checking(num);
    }

    public static void checking(int a) {
        String check = a % 2 == 0 ? "Even" : "Odd";
        System.out.println(a + " is " + check);
    }
}
