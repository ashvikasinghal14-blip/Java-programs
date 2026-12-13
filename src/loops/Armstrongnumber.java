package loops;

import java.util.Scanner;

public class Armstrongnumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num, digit, sum = 0, original;
        System.out.print("Enter a number: ");

        num = scanner.nextInt();

        original = num;

        while(num!=0) {
            digit = num % 10;
            sum = sum + (digit * digit * digit);
            num = num / 10;
        }
        if (sum == original)
            System.out.print("It is an armstrong number");
        else
            System.out.print("It is not an armstrong number");

    }
}
