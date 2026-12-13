package methods;

import java.util.Scanner;

public class ReverseNumber {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        int reverse = reverse(num);
        System.out.println(reverse);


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
