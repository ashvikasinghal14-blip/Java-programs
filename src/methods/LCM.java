package methods;

import java.util.Scanner;

public class LCM {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int first = input.nextInt();

        System.out.print("Enter a number: ");
        int second = input.nextInt();

        int lcm = lcm(first, second);
        System.out.println(lcm);


    }
    public static int lcm(int first, int second){
        int i = 1;
        while (true) {
            int factor = first * i;
            if (factor % second == 0){
                return factor;
            }
            i++;
        }
    }
}
