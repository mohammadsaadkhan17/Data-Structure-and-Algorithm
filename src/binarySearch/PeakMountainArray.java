package binarySearch;

public class PeakMountainArray {

    public static void main(String[] args) {
        int [] element ={1, 2, 9, 8, 7, 4, 2, 1};

        System.out.println(peakIndexInMountainArray(element));
    }


    static  int peakIndexInMountainArray(int[] element) {
    int start = 0;
    int end = element.length - 1;

    while(start < end){
        int mid = start +(end - start)/2;

        if(element[mid] > element[mid + 1]){
            //We are in the desc part of array
            // this may be the ans or my ans will lie on left
            end = mid;
        }else {
              //you are in asc part of the array
            start = mid +1; //bcoz we know that m+1 element > mid element
        }
    }
      //In the end start == end and pointing to the largest no bcoz of the above two checks
        // start and end are always trying to find the max element in the above 2 checks
        //hence, when they are pointing to the same element, that is the max element bcoz this is what check says
        // more elaboration: at every point of time for start and end, they have the best possible answer till that time
       // and if we are saying that only one item is remaining, hence bcoz of above line that is the best possible ans

        return start; // oor end bcoz both are =
    }
}
