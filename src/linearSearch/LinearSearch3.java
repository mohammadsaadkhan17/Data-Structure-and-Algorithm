package linearSearch;

import java.util.Scanner;

public class LinearSearch3 {
    public static void main(String[] args) {
        int[] nums ={4, 6, 2, 7, 9};
        Scanner s =new Scanner(System.in);
        int no= s.nextInt();

        boolean ans = linearSearch3(nums, no);

        System.out.println(ans);
    }


    public static boolean linearSearch3(int[] arr, int target){
        if (arr.length == 0){
            return false;
        }

        for (int element: arr){
            if (element == target){
                return true;
            }
        }
        return false;
    }
}

