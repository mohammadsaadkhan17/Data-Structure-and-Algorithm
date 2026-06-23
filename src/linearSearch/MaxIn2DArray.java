package linearSearch;

public class MaxIn2DArray {
    public static void main(String[] args) {
        int [][]arr ={
                {2, 6, 8},
                {11, 65, 66, 90},
                {34, 56, 52},
                {23, 88, 97}
        };

        int maxValue = max(arr);
        System.out.println(maxValue +" is the maximum value in the 2D Array");
        System.out.println(Integer.MIN_VALUE); //Minimum value int can hold in Java
        System.out.println(Integer.MAX_VALUE); //Maximum value int can hold in Java
    }

    static int max(int[][]arr){
        int max =Integer.MIN_VALUE; //It is the minimum value integer can hold
        for (int[] ints : arr) {
            for (int element : ints) {

                if (element > max) {
                    max = element;
                }
            }
        }
        return max;
    }
}
