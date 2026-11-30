class Solution {
    public int countAsterisks(String s) {
        


        int count = 0;

        boolean flag = true;


        for(int i = 0; i < s.length(); i++){
             
             if(s.charAt(i) == '|'){

                flag = !flag;


             }

             if(s.charAt(i) == '*' && flag == true){

                count++;


             }






        }

        return count;



        
    }
}