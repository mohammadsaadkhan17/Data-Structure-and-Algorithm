package functions;

import java.util.Scanner;

//Print the 3 digit armstrong numbers
public class ArmstrongNo {

    public static void main(String[] args) {

        for (int i = 100; i < 1000; i++) {

            if(isArmstrong(i)){
                System.out.println(i +" ");
            }
        }
    }
    static boolean isArmstrong(int a){
            int original = a;
            int sum =0;
        while(a > 0){
            int rem = a % 10;
            a = a/10;
            sum += rem * rem * rem;
        }

        if (sum == original){
            return true;
        }
        return false;
    }
}
