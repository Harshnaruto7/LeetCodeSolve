class Solution {
    public int search(int[] nums, int target) {

      

          int left = 0;

        int right = nums.length-1;

        int found = -1;


        while(left <= right){

            // calculating Middle value
            int mid = (left + right) / 2;


            if(nums[mid] > target){

                right = mid -1;

            }

            else if( nums[mid] < target){


                left = mid + 1;

            }

            else {


                found = mid;
                break;

            }



        }


        return found;









        
    }
}