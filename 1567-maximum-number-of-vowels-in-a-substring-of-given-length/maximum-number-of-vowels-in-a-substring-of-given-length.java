class Solution {
    public int maxVowels(String s, int k) {

          // First window

        int count = 0;


        for (int i = 0; i < k; i++) {

            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){

                count++;

            }

        }

       

        // We are now checking the maxium window

        int maxCount = count;


        // We are now checking next window

        for (int i = k; i <s.length() ; i++) {

          // We are then checing if the vowel is not there we decrease the count
            if(s.charAt(i-k) == 'a' || s.charAt(i-k) == 'e' || s.charAt(i-k) == 'i' || s.charAt(i-k) == 'o' || s.charAt(i-k) == 'u'){


                count--;


            }

            // We are then making it increase in the window if we find it

            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u'){

                count++;

            }

            // We comparing it with the max cunt then we see which one is greater

            maxCount = Math.max(maxCount,count);


        }


        return maxCount;













        
        
    }
}