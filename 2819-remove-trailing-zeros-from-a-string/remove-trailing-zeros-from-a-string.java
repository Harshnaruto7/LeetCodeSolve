class Solution {
    public String removeTrailingZeros(String num) {

         String ans = "";


        StringBuilder s1 = new StringBuilder(num);




        for (int j = s1.length()-1; j >= 0; j--) {

            if(s1.charAt(j) == '0'){

                s1.deleteCharAt(j);


            }

            else if(s1.charAt(j) != '0'){

                break;
            }



        }



        ans = s1.toString();


       return ans;






        
    }
}