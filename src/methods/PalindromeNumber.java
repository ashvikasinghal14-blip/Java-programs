package methods;

import java.util.Scanner;

public class PalindromeNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        boolean ispalindrome = ispalindrome(num);

        if (ispalindrome) {
            System.out.println("It is a palindrome number");
        } else {
            System.out.println("It is not a palindrome number.");
        }


    }
    public static boolean ispalindrome(int num)
    {
        return num == reverse(num);
    }
    public static int reverse(int num){
        int Newnum = 0;

        while (num > 0) {
            int digit = num % 10;
            Newnum = Newnum * 10 + digit;
            num = num / 10;
        }
        return Newnum;

    }
}
