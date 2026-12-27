class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

          // We need to get the rows and columns

        // m -> Rows
        int m = matrix.length;

        // n -> Columns
        int n = matrix[0].length;


        // We are using Binart search

        int left = 0;

        int right = m * n - 1;


        boolean flag = false;



        while (left <= right){


            // We need to calculate mid
            int mid = left + (right - left) / 2;


            // We need to get the Row and column

            // Mid / n for Row
            // Mid % n for column

            int row = mid / n;

            int column = mid % n;


            // We need to get the value

            int value = matrix[row][column];


            if(value == target){

                flag = true;

                break;

            }

            else if( value > target){

                right = mid -1;



            }

            else {

                left = mid + 1;


            }


        }


        return flag;







        
    }
}