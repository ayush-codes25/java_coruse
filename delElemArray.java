import java.util.Scanner;
public class delElemArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("\n Welcome to the World of element Deletion in Array\n");
        int[] numArr = arrayUtility.inputArray();
        arrayUtility.displayArray(numArr);
        System.out.print("Please enter the element you want to remove from the array: ");
        int del = input.nextInt();
        System.out.println("\n The new refined Array is here below: \n");
        delArray(numArr, del);

    }

    public static int noOfOccurence(int[] arr, int num) {
        int count = 0;
        int i = 0;
        while(i < arr.length) {
            if(arr[i] == num) {
                count++;
            }
            i++;
        }
    return count;    
    }

    public static void delArray(int[] arr, int num) {
        int count = noOfOccurence(arr, num);
        int[] newArr = new int[arr.length - count];
        int i = 0, j = 0;
        while(i < arr.length) {
            if(arr[i] != num) {
                newArr[j] = arr[i];
                j++;
            }
        i++;    
        }
    arrayUtility.displayArray(newArr);    
    }

    
}
