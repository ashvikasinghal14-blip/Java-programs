package basics;
import java.util.Scanner;

public class CompoundInterest {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the principle value: ");
        int principle = input.nextInt();

        System.out.print("Enter the rate: ");
        float rate = input.nextFloat();

        System.out.print("Enter the time: ");
        float time = input.nextFloat();

        double interest = principle * Math.pow((1 + rate / 100), time) ;
        double ci = interest - principle;
        System.out.println("\n result is: " + ci);
    }
}
