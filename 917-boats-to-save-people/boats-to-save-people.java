class Solution {
    public int numRescueBoats(int[] people, int limit) {

        // sort
        Arrays.sort(people);

        System.out.println(Arrays.toString(people));





        int left = 0;
        int right = people.length - 1;
        int count = 0;


        while(left<=right){


            if(people[left] + people[right] <= limit){



                left++;

            }

            right--;
            count++;

        }


        return count;





        
    }
}