package binarySearch;

public class OrderAgnosticBs {

    public static void main(String[] args) {
        int [] arr ={34, 45, 67, 69, 77, 80, 99};
        int target = 77;
        int ans = orderAgnosticBs(arr, target);
        System.out.println(ans);
    }

    static int orderAgnosticBs(int[] arr, int target){

        int start = 0;
        int end = arr.length -1;
        boolean isAsc = arr[start] < arr[end];

        while(start <= end) {
            int mid = start + (end - start) / 2;


            if (isAsc) {
                if (target < arr[mid]){
                    end = mid -1;
                } else if (target > arr[mid]){
                    start = mid +1;
                }
                else{
                    return mid;
                }
            }

            else{
                if(target < arr[mid]){
                    start = mid +1;
                }else if(target > arr[mid]){
                     end = mid -1;
                } else{
                    return mid;
                }
            }
        }
        return -1;
    }


}
