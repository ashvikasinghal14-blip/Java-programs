package arrays;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] arr = {3, 6, 8, 87, 65 ,9, 4, 68, 23, 98, 34};
        System.out.print("Enter a number: ");

        int num = input.nextInt();

        boolean isfound = isfound(arr,num);

        if (isfound){
            System.out.println("Number found in array");
        } else {
            System.out.println("Number not found in array");
        }

    }

    public static boolean isfound(int[] arr, int num) {
        int index = 0;

        while (index < arr.length) {
            if (arr[index] == num){
                return true;
            }
            index++;
        }
        return false;

    }
}
