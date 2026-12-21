class Solution {
    public int maxProductDifference(int[] nums) {

            // Sorting
        Arrays.sort(nums);



        // We are taking Maxiumum
        int max1 = nums[nums.length-1];
        int max2 = nums[nums.length-2];

        // We are taking Minium
        int min1 = nums[0];
        int min2 = nums[1];


        // The product Difference of two
        int productDifference = (max1 * max2) - (min1 * min2);



        return productDifference;










        
    }
}