package linearSearch;

public class LinearSearch {

    public static void main(String[] args) {

        int []nums ={32,45,6,5,7,-2,-4,9};
        int target =9;

        int ans =linearSearch(nums, target);
        //Search in the array return the index if item found
        //Otherwise if not found return -1

        System.out.println(ans);
    }

    static int linearSearch(int[] arr, int target){
        if (arr.length ==0){

            return -1;
        }

        //run for loop
        for (int index = 0; index < arr.length; index++) {

            //check for element at every index if it is  = target
            int element = arr[index];

            if (element == target){
                return index;
            }

        }

        //This line will execute if none of the above return statement is executed
        //Hence the target not found

        return -1;
    }
}
