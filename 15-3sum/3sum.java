class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

         List<List<Integer>> result = new ArrayList<>();

            // sorting
            Arrays.sort(nums);

            for (int i = 0; i < nums.length-2; i++) {

                if(i > 0 && nums[i] == nums[i-1]){

                    continue;

                }

                int left = i + 1;

                int right = nums.length -1;

                while(left<right){

                    int sum = nums[i] + nums[left] + nums[right];


                    if(sum == 0){
                        ArrayList<Integer> list1 = new ArrayList<>();

                        // triplet found

                        list1.add(nums[i]);
                        list1.add(nums[left]);
                        list1.add(nums[right]);

                            result.add(list1);


                        left++;
                        right--;


                        while(left<right && nums[left] == nums[left-1]) left++;

                        while (left<right && nums[right] == nums[right+1]) right--;

                    }

                    else if(sum < 0){
                        left++;
                    }

                    else if(sum > 0){
                        right--;
                    }

                }

            }

            return result;



        
    }
}