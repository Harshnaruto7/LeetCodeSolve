class Solution {
    public char repeatedCharacter(String s) {

         HashSet<Character> set1 = new HashSet<>();


        for (int i = 0; i < s.length(); i++) {


            if(set1.contains(s.charAt(i))){


                return s.charAt(i);

            }

            set1.add(s.charAt(i));

        }

        return s.charAt(0);


        
    }
}