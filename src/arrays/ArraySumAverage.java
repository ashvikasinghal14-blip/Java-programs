package arrays;

import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        int[] numArray = ArrayUtility.inputArray();
        long sum = sum(numArray);
        int avg = avg(numArray);
        System.out.println("The sum of array is:" + sum);
        System.out.println("The average of array is:" + avg);
    }

    public static long sum(int[] numArray) {
        long sum = 0;
        int i = 0;
        while (i < numArray.length) {
            sum = sum + numArray[i];
            i++;
        }
        return sum;
    }

    public static int avg(int[] numArray) {
        long sum = sum(numArray);
        return (int) (sum / numArray.length);
    }
}
