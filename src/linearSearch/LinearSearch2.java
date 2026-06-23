package linearSearch;

import java.util.Scanner;

public class LinearSearch2 {
    public static void main(String[] args) {
        int[] nums ={4, 6, 2, 7, 9};
        Scanner s =new Scanner(System.in);
        int no= s.nextInt();

        int ans = linearSearch2(nums, no);

        System.out.println(ans);
    }


    public static int linearSearch2(int[] arr, int target){
        if (arr.length == 0){
            return -1;
        }

        for (int element: arr){
            if (element == target){
                return target;
            }
        }
        return -1;
    }
}
