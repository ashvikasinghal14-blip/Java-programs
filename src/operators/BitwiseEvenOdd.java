package operators;
import java.util.Scanner;

//Program to check whether a number is even or odd using bitwise operator
public class BitwiseEvenOdd {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = input.nextInt();

        if ((num & 1) == 1) {
            System.out.println("your number is odd");
        } else{
            System.out.println("your number is even");
        }
    }
}
