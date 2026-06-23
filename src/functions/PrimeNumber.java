package functions;

import java.util.Scanner;

public class PrimeNumber {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = s.nextInt();

        boolean ans = isPrime(n);
        System.out.println(ans);
    }

    static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }
        int a = 2;
        while (a * a <= n) {
            if(n % a == 0){
                return false;
            }
            a++;
        }

        if (a * a > n){
            return true;
        }
        return false;
    }

}
