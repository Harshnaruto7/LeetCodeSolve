class Solution {
    public int secondHighest(String s) {
          

          // first take the Integer in array

        ArrayList<Integer> list1 = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);


            if(Character.isDigit(ch)){

                int num = ch - '0';

                list1.add(num);

            }


        }


        if(list1.size() == 0){
          

          return -1;


        }

       

        int arr[] = new int[list1.size()];


        for (int i = 0; i < list1.size(); i++) {


            arr[i] = list1.get(i);


        }


        Arrays.sort(arr);

        int secondMax = -1;


        for (int i = arr.length-1; i > 0 ; i--) {

            if(arr[i] == 1 && arr[i-1] != 0){
                 
                 secondMax = -1;

                 break;


            }


            if(arr[i] > arr[i-1]){

                secondMax = arr[i-1];
                break;


            }



        }

       return secondMax;



        
    

        
    }
}