package conditionals;
import java.util.Scanner;

public class LeapYear {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the year: ");
        int year = input.nextInt();

        if (year % 400 == 0)
        {
            System.out.println("leap year");
        }
        else if (year % 4 == 0 && year % 100 != 0){
            System.out.println("leap year");
        }
        else {
            System.out.println("not a leap year");
        }

    }
}
