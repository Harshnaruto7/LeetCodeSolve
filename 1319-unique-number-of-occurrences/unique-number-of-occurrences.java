class Solution {
    public boolean uniqueOccurrences(int[] arr) {

          HashMap<Integer,Integer> map1 = new HashMap<>();

        boolean flag = true;

        for(int num : arr){

            map1.put(num,map1.getOrDefault(num,0)+1);

        }

        // using Hashset

        HashSet<Integer> set1 = new HashSet<>();

        for(int frequency : map1.values()){
            
            // we are checking if the element is new I mean the frequency that we get from the hashmap , we check that if that is not of the other then true the if block dont execute there but if another element have same frequency then that hashmap will have same frequency element 
            if(!set1.add(frequency)){

                flag = false;
                break;
                
            }


        }

        return flag;




        
    }
}