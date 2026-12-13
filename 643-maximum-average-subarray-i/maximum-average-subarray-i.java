class Solution {
    public double findMaxAverage(int[] nums, int k) {

           double current = 0;


        // The first window first we see
        // According to the first window length we see this
        for (int i = 0; i < k; i++) {


            current = current + nums[i];

        }

        double max = current/k;




        // We will also see for the next window we will have
        // j <= arr.length-k to get all window in line
        for (int j = 1; j <= nums.length-k; j++) {

            // current old sum - old value at first + new value at last
            current = current - nums[j-1] + nums[j+k-1];

            if(current / k > max){

                max = current/k;


            }




        }


       return max;





        
    }
}