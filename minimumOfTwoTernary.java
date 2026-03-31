import java.util.Scanner;
public class minimumOfTwoTernary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int num1 = input.nextInt();
        System.out.print("Enter 2nd number: ");
        int num2 = input.nextInt();
        minimum(num1,num2);
    }

    public static void minimum(int first, int second) {
        int min = first > second ? second : first;
        System.out.println(min + " is minimum");
    }
}
