package methods;
import java.util.Scanner;

public class MultiplicationTable {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        printMultiplicationTable(num);


    }
    public static void printMultiplicationTable(int num){
        int i = 1;
        while (i <= 10){
            System.out.println(num + "X" + i + " = " + (num * i));
            i++;
        }

    }
}
