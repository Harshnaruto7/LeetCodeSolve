class Solution {
    public int countGoodSubstrings(String s) {

         // We have to find that no repeted letters are there in the lot of 3 elements


        // Checking the lot with the first element


        char arr[] = s.toCharArray();

       

        // we take window like this
        // abcd = [abc]d
        // where we compare a != b and a != c and finally c != d

        int count = 0;


        // we are taking arr.length-2 because we have seen that we taking [i+2] for adding
        for (int i = 0; i < arr.length-2; i++) {


            if(arr[i] != arr[i+1] && arr[i] != arr[i+2] && arr[i+1] != arr[i+2]){


                count++;

            }


        }

        return count;




        
    }
}