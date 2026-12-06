class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {

             
                                                            
                                                            
      boolean flag = true;                                       
                                                            
                                                            
     if(target.length != arr.length){                           
                                                            
         flag = false;                                          
          System.out.println(" The length not equal : " + flag); 
                                                            
           }                                                          
                                                            
                                                                                        
                                                            
                                                            
          Arrays.sort(arr);
          Arrays.sort(target); 



        return Arrays.equals(target,arr);                                         
                                                                       
                                                     
                                                            
                      
                                                            
                                                            
                                                            
        
    }
}