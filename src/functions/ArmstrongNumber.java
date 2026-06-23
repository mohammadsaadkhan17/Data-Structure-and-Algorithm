package functions;

import java.util.Scanner;

//Check whether the given number is armstrong or not
public class ArmstrongNumber {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = s.nextInt();

        boolean armstrong = isArmstrong(n);

        System.out.println(armstrong);

    }

    static boolean isArmstrong(int n) {

        int original = n;
        int sum = 0;

        while (n > 0) {
            int rem = n % 10;
            n = n/10;
            sum = sum + rem * rem * rem;
        }
        if (original == sum) {
            System.out.println(n+ "is Armstrong.");
            return true;
        }
        return false;

       /* Or
        return (sum == original); */
    }
}
