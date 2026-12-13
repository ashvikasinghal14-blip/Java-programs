package basics;
import java.util.Scanner;

public class TemperatureConverter {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the temp in F: ");
        float feh = input.nextFloat();

        float cel = (feh - 32) * 5 / 9;

        System.out.println("\n result is: " + cel);
    }
}
