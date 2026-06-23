package functions;

import java.util.Arrays;

public class ChangeValue {
    public static void main(String[] args) {
        int arr[] ={1,3,4,5,8};

        change(arr);

        System.out.println(Arrays.toString(arr));
    }

     static void change(int[] arr) {

        arr[0] = 20; // Here we are modifying. If you make change to the object via this reference variable, same object will be changed
    }
}
