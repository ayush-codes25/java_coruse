public class checkSorting {
    public static void main(String[] args) {
        System.out.println("\n Welcome to the World of Sorting of an Array\n");
        int[] arr = arrayUtility.inputArray();
        arrayUtility.displayArray(arr);
        if(checkAscending(arr) == true || checkDescending(arr) == true) {
            System.out.println("The array is Sorted");
        } else {
            System.out.println("The array is NOT sorted");
        }

    }

    public static boolean checkAscending(int[] numArr) {
        int i = 1;
        while(i < numArr.length) {
            if(numArr[i-1] > numArr[i]) {
                return false;
            }
        i++;    
        }   
        return true;
    }

    public static boolean checkDescending(int[] numArr) {
        int i = 1;
        while(i < numArr.length) {
            if(numArr[i-1] > numArr[i]) {
                return false;
            }
        i++;    
        }   
        return true;
    }
}
