import java.util.Scanner;
public class arrayUtility {

    public static int[] inputArray() {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the size of array: ");
        int size = input.nextInt();
        int[] arr = new int[size];
        int i = 0;
        while(i < size) { 
            System.out.print("Please enter the element no. "+ (i+1) + ": ");
            arr[i] = input.nextInt();
            i++;
        }
        // input.close();
        return arr;
    }

    public static void displayArray(int[] arr) {
        System.out.println("The entered Array is:");
        int i = 0;
        while(i < arr.length) {
            System.out.print(arr[i] + " ");
            i++;
        }
        System.out.println();
    }
}