class Solution {
    public int countNegatives(int[][] grid) {


        // Rows

        int row = grid.length;


        // Columns

        int columns = grid[0].length;


        int count = 0;


        for (int i = 0; i < row; i++) {



            int left = 0;


            int right = columns - 1;



            while (left <= right){


                int mid = left + (right - left) / 2;


                if(grid[i][mid] < 0){

                    // We found the negative number but there could be more

                        right = mid -1;
                }


                else{

                    // We need to go further to find the numbers

                    left = mid +1;

                }


            }


           // We are just adding the number of negative number in the row

            count = count + (columns - left);

            
        }


        return count;













        
    }
}