package linearSearch;
// https://leetcode.com/problems/richest-customer-wealth/
public class MaxWealth {
    public static void main(String[] args) {

    }
}

class Solution {
    public int maximumWealth(int[][] accounts) {
        //person =row
        //account =col

        int ans =Integer.MIN_VALUE;

        for(int person =0; person < accounts.length; person++){
            //When you start a new col, take a new sum for that row
            int sum =0;
            for(int account =0; account < accounts[person].length; account++){

                sum+= accounts[person][account];

            }

            //now we have sum of accounts of a person
            if(sum > ans){
                ans = sum;
            }
        }
        return ans;
    }
}