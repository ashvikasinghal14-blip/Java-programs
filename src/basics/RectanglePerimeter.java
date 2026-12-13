package basics;
import java.util.Scanner;

public class RectanglePerimeter {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the length: ");
        double length = input.nextDouble();

        System.out.print("Enter the breadth: ");
        double breadth = input.nextDouble();

        double perimeter = 2 * (length + breadth);

        System.out.println("\n result is: " + perimeter);
    }
}
