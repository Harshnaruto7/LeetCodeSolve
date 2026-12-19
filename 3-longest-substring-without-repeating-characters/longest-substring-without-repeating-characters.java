class Solution {
    public int lengthOfLongestSubstring(String s) {




        HashSet<Character> set1 = new HashSet<>();


        int left = 0;

        int maxLength = 0;


        for (int right = 0; right < s.length(); right++) {

            // We are getting the current
            char current = s.charAt(right);


            while (set1.contains(current)){

                // We are moving the left character at here
                set1.remove(s.charAt(left));

                left++;

            }


            // We are getting the Set value
            set1.add(current);


            // We are getting the window length in here

            int windowLength = right - left + 1;


            // We are getting the max length

           maxLength = Math.max(maxLength,windowLength);
            
        }


        return maxLength;














        
    }
}