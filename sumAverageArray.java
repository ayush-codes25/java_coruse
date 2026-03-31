public class sumAverageArray {
    public static void main(String[] args) {
        System.out.println("\n Welcome to the World of Sum & Average!\n");
        int[] numArr = arrayUtility.inputArray();
        arrayUtility.displayArray(numArr);
        int sum = arraySum(numArr);
        float avg = arrayAverage(numArr);
        System.out.println("The Sum of all elements of the Array is: " + sum);
        System.out.println("The average of sum of all elements of the the Array is: " + avg);
    }

    public static int arraySum(int[] arr) {
        int sum = 0;
        int i = 0;
        while(i < arr.length) {
            sum += arr[i];
            i++;
        }
        return sum;
    }

    public static float arrayAverage(int[] numArr) {
        float avg;
        int sum = arraySum(numArr);
        avg = (float) sum/numArr.length;
        return avg;
    }
}
