/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {

         int left = 1;
        int right = n;
        int found = -1;



        while(left <= right){

            int mid = left + (right - left) / 2;


            // We are calling the API
             int apiResponse =   guess(mid);


            // This is when the guess is correct
            if(apiResponse == 0){

                // This mean we found the number in here
                found = mid;

                return found;

                


            }



            // This means our number is higher than what the pick is from their side
           else if(apiResponse == -1 ){

                right = mid -1;

            }


           // We guess to low in here
            else if( apiResponse == 1){

                left = mid + 1;



            }







        }


        return found;













        
    }
}