class Solution {
    public boolean isPerfectSquare(int num) {


        if(num == 1){

            return true;



        }

          long left = 1;

        long right = num/2;

        boolean flag = false;



        while(left <= right){

            // Taking out mid

            long mid = left + (right - left) / 2;

             long midSquare = mid * mid; 


            if(midSquare == num){

                flag = true;

                break;

            }

            else if(midSquare > num){


                right = mid -1;


            }

            else{

                left = mid + 1;


            }



        }


       return flag;















        
    }
}