package methods;

import java.util.Scanner;

public class Factorial {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        long fact = factorial(num);
        System.out.println(fact);


    }
    public static long factorial(int num){
        long fact = 1;
        int i = 1;
        while (i <= num){
            fact = fact * i;
            i++;
        }
        return fact;

    }
}
