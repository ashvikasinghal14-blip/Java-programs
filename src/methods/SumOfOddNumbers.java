package methods;

import java.util.Scanner;

public class SumOfOddNumbers {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        int sum = oddsum(num);
        System.out.println(sum);


    }
    public static int oddsum(int num){
        int sum = 0;
        int i = 1;
        while (i <= num){
            sum = sum + i;
            i += 2;
        }
        return sum;

    }
}
