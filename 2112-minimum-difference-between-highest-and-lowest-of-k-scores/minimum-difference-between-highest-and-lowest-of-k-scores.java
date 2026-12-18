class Solution {
    public int minimumDifference(int[] nums, int k) {


        if(k==1){


            return 0;
        }

          Arrays.sort(nums);

        


        int currentMax = Integer.MIN_VALUE;

        int currentMin = Integer.MAX_VALUE;

        // First window
        for (int i = 0; i < k; i++) {

            currentMax = Math.max(currentMax,nums[i]);
            currentMin = Math.min(currentMin,nums[i]);

        }

        int lowestDifference = Math.abs(currentMax-currentMin);


        for (int i = 1; i <= nums.length-k ; i++) {

            // We need to reset the Max and the Min so that we can get the value while sliding it

             currentMax = Integer.MIN_VALUE;
             currentMin = Integer.MAX_VALUE;


            for (int j = i; j < i+k ; j++) {

                currentMax = Math.max(currentMax,nums[j]);
                currentMin = Math.min(currentMin,nums[j]);

            }

           // We are now getting the current difference
            lowestDifference = Math.min(Math.abs(currentMax-currentMin),lowestDifference);


        }


         

         return lowestDifference;





        
    }
}