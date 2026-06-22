package arraysAndArrayList;

import java.util.Arrays;
import java.util.Scanner;

public class Input {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int[] arr = new int[5];

        for (int i=0; i< arr.length; i++){

            arr[i] = s.nextInt();
        System.out.println(arr[i]);

        }
            System.out.println(Arrays.toString(arr));


        for (int a : arr){ //For every element in an array, print the element

            System.out.println(a+" "); //Here a represents the element of an array
        }
    }
}
