package binarySearch;

public class SearchInMountain {

    public static void main(String[] args) {

    }

    int search(int[] arr, int target){
        int peak = peakIndexInMountainArray(arr);

        if(target )
    }

    public int peakIndexInMountainArray(int [] arr) {
        int start = 0;
        int end = arr.length -1;

        while (start < end){
            int mid = start +(end - start)/2;

            if(arr[mid] > arr[mid +1]){
                end = mid;
            }else{
                start = mid +1;
            }
        }

        return -1;

    }

    static int binarySearch(int [] arr, int target, int start, int end){

        while(start <= end){

            int mid = start +(end -start)/2;

            if(arr[target] < arr[mid]){
                end = mid -1;
            } else if (arr[target] > arr[mid]) {
                start = mid +1;
            } else{
                return mid;
            }
        }

        return -1;
    }
}
