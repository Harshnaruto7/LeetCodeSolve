class Solution {
    public int characterReplacement(String s, int k) {



       char char1[] =  s.toCharArray();


        HashMap<Character, Integer> set1 = new HashMap<>();


        int left = 0;
        int right = 0;
        int count = 0;


        // The replacement

        int replacement = 0;


        // Sliding window

        // We are checking the first window

        for ( right = 0; right < char1.length; right++) {

            set1.put(char1[right],set1.getOrDefault(char1[right],0)+1);


            // We are trying to get the maximum frequency
            int maxFrequency = 0;

            for(int frequency : set1.values()){

                maxFrequency = Math.max(frequency,maxFrequency);

            }


            // Getting window length

            int windowLength = right - left + 1;

            // We need to replacae

             replacement = Math.abs(windowLength - maxFrequency);


             if(replacement > k){

                 // Here if found that in here we decrease the value
                 set1.put(char1[left] , set1.getOrDefault(char1[left],0)-1);


                 left++;


             }

             // We are calculating longest window length
             count = Math.max(count, right-left+1);



        }

     

        return count;










        
    }
}