class Solution {
    public int maxArea(int[] height) {

         int maxArea = 0;

        int left = 0;

        int right = height.length - 1;



        while(left<=right){

            // rectangle area

            int rectangleWidth = right - left;

            // we are taking the smallest height
            int rectangleHeight = Math.min(height[left],height[right]);

            // rectangle area
            maxArea = Math.max(maxArea,rectangleHeight * rectangleWidth);



            if(height[left]<height[right]){

                left++;

            }

            else {


                right--;

            }

        }

          return maxArea;


        
    }
}