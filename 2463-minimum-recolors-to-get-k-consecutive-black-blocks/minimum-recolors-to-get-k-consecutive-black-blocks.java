class Solution {
    public int minimumRecolors(String blocks, int k) {

                // The count for white blocks
        int count = 0;



        // We are calculating the white block for first window

        for (int i = 0; i < k; i++) {

            if(blocks.charAt(i) == 'W'){

                count++;


            }


        }

        // We will then see the minium count

        int minCount = count;



        // Then we are going to the next window

        for (int j = k; j < blocks.length(); j++) {


            // We then remove the outgoing element
            // j-k

            if(blocks.charAt(j-k) == 'W'){

                count--;

            }

            // Then if we again encounter element
            // j

            if(blocks.charAt(j) == 'W'){

                count++;


            }

            minCount = Math.min(minCount,count);




        }


        // Then we will check the minium count of white that is going to be the element that we need to color

        return minCount;



        
    }
}