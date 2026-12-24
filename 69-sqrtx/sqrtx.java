class Solution {
    public int mySqrt(int x) {


        if(x == 0 || x == 1){

            return x;


        }



        // Using binary search to find the number

        int left = 1;

        int right = x;

        int mid = -1;


        





        while(left <= right){


            // Calculating mid
            mid = left + (right - left) / 2;


            // Then if the Square of Mid is equal to the Number we got it

            if((long) mid * mid == (long) x){


                return mid;

                


            }


            else if((long) mid * mid > (long) x){

                right = mid -1;


            }

            else if((long) mid * mid < (long) x){


                left = mid + 1;


            }



        }


        return Math.round(right);




        
    }
}