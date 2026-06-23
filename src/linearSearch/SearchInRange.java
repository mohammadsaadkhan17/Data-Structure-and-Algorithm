package linearSearch;

//Search for the 3 in the range [3, 6]
public class SearchInRange {
    public static void main(String[] args) {
        int[] nums = {3, 6, 8, 2, 4, 6, 8, 9, 0, 1};
        int target = 4;

        int ans = search(nums, target, 3, 6);
        System.out.println(ans);
    }

    static int search(int[] arr, int target, int start, int end){
        if (arr.length == 0){
            return -1;
        }
        for (int index = start; index <=end; index++){
            int element =arr[index];
            if (element == target){
                return index;
            }
        }
        return -1;
    }
}
