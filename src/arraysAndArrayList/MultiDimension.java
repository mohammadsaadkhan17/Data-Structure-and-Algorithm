package arraysAndArrayList;

import java.util.Arrays;

public class MultiDimension {

    public static void main(String[] args) {
    /*
         1 2 3
         4 5 6
         7 8 9

        int arr[] [] = new int[3][]; //Column value is not necessary to specify,
        because individual array size can vary as shown below
    */

        int[][] arr = {
                {1, 2, 3, 4}, // 0th index
                {5, 6}, // 1st index
                {7, 8, 9} // 2nd index -> arr[2] ={7, 8, 9} and arr[2][0] = 7
        };

        System.out.println(arr.length); //no of rows ie, 3


        for (int row =0; row < arr.length; row++){

            //For each column in every row
            for(int col =0; col <arr[row].length; col++){

                System.out.print(arr[row][col]+" ");
            }

            System.out.println();
        }

        // Using toString method
        for (int row = 0; row < arr.length; row++){

            System.out.println(Arrays.toString(arr[row]));
        }

        //Using enhanced for loop
        for (int[] a: arr){
            System.out.println(Arrays.toString(a));
        }
    }
}
