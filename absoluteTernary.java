import java.util.Scanner;
public class absoluteTernary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        absoluteTernary absTern = new absoluteTernary();
        absTern.absolute(num);

    }

    public void absolute(int a) {
        int abso = a < 0 ? a*(-1) : a;
        System.out.println(abso);
    }
}
