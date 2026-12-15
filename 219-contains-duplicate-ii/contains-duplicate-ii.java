class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

          HashSet<Integer> set1 = new HashSet<>();

        boolean flag = false;

        if(k == 0){

          return flag;

        }


        for (int i = 0; i < nums.length; i++) {


            // This is when the same element is found
            if(set1.contains(nums[i])){

                flag = true;

                break;
                

            }

           // We are removing old element if the window is full
            if(set1.size() == k){

                set1.remove(nums[i-k]);

            }


            // Adding the current value

            set1.add(nums[i]);


        }


        return flag;




        
    }
}