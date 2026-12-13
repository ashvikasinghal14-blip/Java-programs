package methods;

import java.util.Scanner;

public class GCD {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int first = input.nextInt();

        System.out.print("Enter a number: ");
        int second = input.nextInt();

        int gcd = gcd(first, second);
        System.out.println(gcd);


    }
    public static int gcd(int first, int second){
        int gcd = 1;
        int i = 2;
        int least = least(first, second);
        while (i <= least){
            if (first % i == 0 && second % i == 0){
                gcd = i;
            }
            i++;
        }
        return gcd;
    }
    public static int least(int first, int second){
        if (first < second) {
            return first;
        } else {
            return second;
        }

    }
}
