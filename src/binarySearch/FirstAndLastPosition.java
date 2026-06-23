package binarySearch;

import java.util.Arrays;

// https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
public class FirstAndLastPosition {

    public static void main(String[] args) {

        int[] nums = {4, 6, 8, 8, 9, 11};
        int target = 8;

        int[] answer = searchRange(nums, target);


        System.out.println(Arrays.toString(answer));


    }

    public static int[] searchRange(int[] nums, int target) {

        int[] ans = {-1, -1}; //If I didn't find the element then I will return this
//        int start = search(nums, target, true);
//        int end = search(nums, target, false);
//
//        ans[0] = start;
//        ans[1] = end;

        //Or

        ans[0] = search(nums, target, true);

        if (ans[0] != -1) {
            ans[1] = search(nums, target, false);
        }

        return ans;
    }

    //This function returns the index value of the target
    static int search(int[] nums, int target, boolean findStartIndex) {

        int ans = -1; //If I didn't find the element then I will return this
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {

                //potential answer found
                ans = mid;

                if (findStartIndex) {

                    end = mid - 1;

                } else {

                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}
