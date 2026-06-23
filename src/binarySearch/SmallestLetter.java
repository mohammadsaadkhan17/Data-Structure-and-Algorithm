package binarySearch;

// https://leetcode.com/problems/find-smallest-letter-greater-than-target/description/
public class SmallestLetter {

    public static void main(String[] args) {

        char[] letters = {'a', 'c', 'f', 'h', 'j', 'p'};
        char target ='c';
        char ans = smallestLetter(letters, target);
        System.out.println("the answer is: "+ans);

    }

    static char smallestLetter(char[] letters, char target){

        int start = 0;
        int end = letters.length-1;


        while(start <=end){
        int mid = start +(end -start)/2;
             if(target < letters[mid]){
                 end = mid - 1;
             }
             else{
                 start = mid + 1;
            }

        }
        return letters[start % letters.length];
    }
}
