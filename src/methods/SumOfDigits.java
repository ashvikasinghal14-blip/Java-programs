package methods;

import java.util.Scanner;

public class SumOfDigits {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        int sum = Sumofdigits(num);
        System.out.println(sum);


    }
    public static int Sumofdigits(int num){
        int sum = 0;
        while (num > 0) {
            sum  = sum + (num % 10);
            num = num / 10;
        }
        return sum;

    }
}
