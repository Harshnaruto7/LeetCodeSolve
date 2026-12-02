class Solution {
    public String reverseWords(String s) {

        String ans = "";


        StringBuilder s1 = new StringBuilder("");


        String words[] = s.split(" ");

        for (int i = 0; i < words.length; i++) {


            s1 = new StringBuilder(words[i]);


          ans  = ans + s1.reverse().toString() + " ";








        }

        return ans.trim();



        
    }
}