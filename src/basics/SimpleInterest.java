package basics;
import java.util.Scanner;

public class SimpleInterest {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the principle value: ");
        int principle = input.nextInt();

        System.out.print("Enter the rate: ");
        float rate = input.nextFloat();

        System.out.print("Enter the time: ");
        float time = input.nextFloat();

        float interest = (principle * rate * time) / 100;

        System.out.println("\n result is: " + interest);
    }
}
