class Solution {
    public int[] decrypt(int[] code, int k) {

         int n = code.length;

        int result[] = new int[n];

        if(k==0){

            for(int i=0;i<n;i++){

            result[i] = 0;



            }

            return result;



        }


        for (int i = 0; i < n; i++) {

            if(k>0){

                for (int j = i+1; j < i+1+k; j++) {


                    result[i] = result[i] + code[j%n];
                    
                }
            }

            else if(k<0){

                for (int j = i-1; j >i-1-Math.abs(k) ; j--) {


                    result[i] = result[i] + code[((j%n)+n)%n];

                    
                }



            }



            
        }


        return result;




        
    }
}