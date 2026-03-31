public class reverseArray {
    public static void main(String[] args) {
        System.out.println("\n Welcome to the World of Reversed Array\n ");
        int[] numArr = arrayUtility.inputArray();
        arrayUtility.displayArray(numArr);
        System.out.println("The Reversed Array is below:");
        displayReverseArray(numArr);

    }

    public static void displayReverseArray(int[] arr) {
        int[] newArr = new int[arr.length];
        int i = 0, j = arr.length-1;
        while(i < arr.length) {
            newArr[i] = arr[j];
            i++;
            j--;
        }
        arrayUtility.displayArray(newArr);
    }
}
