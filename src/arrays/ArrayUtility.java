package arrays;

import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int size = input.nextInt();
        int[] nums = new int[size];    //array declaration
        int i = 0;
        while (i < size) {
            System.out.print("Enter the value of element " + (i+1) + ": " );
            nums[i] = input.nextInt();  //value input at each index
            i++;

        }
        return nums;
    }
}
