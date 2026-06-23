package arraysAndArrayList;

import java.util.Arrays;

public class PassinginFunctions {
    public static void main(String[] args) {
        int [] nums = {4, 5, 6, 7};

        System.out.println(Arrays.toString(nums));

        change(nums);
        System.out.println(Arrays.toString(nums));

    }
    static void change(int[] a){
        a[0] = 3;
    }
}
