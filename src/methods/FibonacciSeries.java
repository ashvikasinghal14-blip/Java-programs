package methods;
import java.util.Scanner;

public class FibonacciSeries {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        printfibonacci(num);
    }
    public static void printfibonacci(int num){
        if (num < 0) return;
        System.out.print("0 ");

        if (num == 0) return;
        System.out.print("1 ");

        int first = 0, second = 1;

        while (first + second <= num) {
            int third = first + second;
            System.out.print(third + " ");;

            first = second;

            second = third;
        }
    }
}
