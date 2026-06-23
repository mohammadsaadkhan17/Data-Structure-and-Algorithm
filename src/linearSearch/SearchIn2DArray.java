package linearSearch;

import java.util.Arrays;

public class SearchIn2DArray {
    public static void main(String[] args) {
        int[][]arr ={
                {45, 65, 21},
                {23, 55},
                {12, 34, 56,78, 44}
        };

        int target =23;
        int [] ans =search(arr, target);  //Format of return value {row, col}
        System.out.println(Arrays.toString(ans));
    }

    static int[] search(int [][]arr, int target){

        for(int row =0; row < arr.length; row++){
            for (int col =0; col < arr[row].length; col++){
                if(arr[row][col] ==target){

                    return new int[]{row, col};

                }
            }
        }
        return new int[]{-1, -1};
    }
}
