class Solution {
    public int arrangeCoins(int n) {
         long left = 1;

         long  right = n;


        long ans = 0;



        while(left <= right){


            long middle = left + (right - left) / 2;


            // We are using this formula n * (n + 1) / 2


            long requiredCoins = middle * (middle + 1) / 2 ;



            if(requiredCoins <= n){


                // We got suffecient coins to full row we can search further


                ans = middle;


                left = middle + 1;

            }

            else {

                // We need to see here that right more no suffecient row so we going back

                right = middle -1;


            }


        }


        return (int) ans;



        
    }
}