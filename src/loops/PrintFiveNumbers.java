package loops;
import java.util.Scanner;

// Taking input from user then printing a number
public class PrintFiveNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int i = 1;

        while (i <= 5) {
            System.out.print("Enter number: ");
            int num = input.nextInt();

            System.out.println("Number is: " + num);
            i++;
        }
    }

}
