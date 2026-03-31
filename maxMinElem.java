public class maxMinElem {
    public static void main(String[] args) {
        System.out.println("\n Welcome to the World of Maxima & Minima\n");
        int arr[] = arrayUtility.inputArray();
        arrayUtility.displayArray(arr);
        int max = maxima(arr);
        int min = minima(arr);
        System.out.println("The maximum element in the array is: " + max);
        System.out.println("The minimum element in the array is: " + min);

    }

    public static int maxima(int[] numArr) {
        int max = numArr[0];
        int i = 1;
        while(i < numArr.length) {
            if(numArr[i] > max) {
                max = numArr[i];
            }
        i++;    
        }
        return max;
    }

    public static int minima(int[] numArr) {
        int min = numArr[0];
        int i = 0;
        while(i < numArr.length) {
            if(numArr[i] < min) {
                min = numArr[i];
            }
        i++;    
        }
        return min;
    }
}
