import java.util.Scanner;
public class noOfOccurence {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n Welcome to the World of Occurences!\n");
        int arr[] = arrayUtility.inputArray();
        arrayUtility.displayArray(arr);
        System.out.print("Please enter the number whose occureneces needs to be found: ");
        int find = input.nextInt();
        int num = noOfOccurences(arr, find);
        System.out.println("The number " + find + " is " + num + " times in the array.");
    }
    
    public static int noOfOccurences(int[] numArr, int num) {
        int count = 0;
        int i = 0;
        while(i < numArr.length) {
            if(numArr[i] == num) {
                count++;
            }
        i++;    
        }
        return count;
    }
}
