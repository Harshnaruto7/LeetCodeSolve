class Solution {
    public int findKthPositive(int[] arr, int k) {

          // We are using Binary Search

        int left = 0;

        int right = arr.length -1;


        while(left <= right){


            int mid = left + (right - left) / 2;



            // We are find the missing number before it

            int missingNumber = arr[mid] - (mid + 1);



            if(missingNumber >= k){

                // If missing number is greater than K which then we go left to find the number which is equal to k

                right = mid - 1;

            }

            else {

                // If the missing number that we have find is less than k then we go further right


                left = mid + 1;


            }



        }

        int answer = left + k;


        return answer;


















        
    }
}