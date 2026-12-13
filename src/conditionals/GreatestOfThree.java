package conditionals;
import java.util.Scanner;

public class GreatestOfThree {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first num: ");
        int firstnum = input.nextInt();

        System.out.print("Enter the second num: ");
        int secondnum = input.nextInt();

        System.out.print("Enter the third num: ");
        int thirdnum = input.nextInt();

        if (firstnum >= secondnum && firstnum >= thirdnum)
        {
            System.out.println(firstnum + " is the greatest");
        }
        else if (secondnum >= firstnum && secondnum >= thirdnum)
        {
            System.out.println(secondnum + " is the greatest");
        }
        else {
            System.out.println(thirdnum + " is the greatest");
        }

    }
}
