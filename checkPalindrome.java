public class checkPalindrome {
    public static void main(String[] args) {
        System.out.println("\n Welcome to the World of Palindrome Checking!\n");
        int[] numArr = arrayUtility.inputArray();
        arrayUtility.displayArray(numArr);
        if (palindrome(numArr)) {
            System.out.println("The array is a Palindrome");
        } else {
            System.out.println("The array is NOT a Palindrome");
        }

    }

    public static boolean palindrome(int[] arr) {
        int[] newArr = new int[arr.length];
        int i = 0, j = arr.length-1;
        while(i < j) {
            if(arr[i] != arr[j]) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}

