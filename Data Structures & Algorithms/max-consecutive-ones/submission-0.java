class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
      int cons = 0;
      int rem = 0;
    
      
        for ( int i = 0; i < nums.length; i++) {
         if( nums[i]  == 1){
            cons ++;
         }

         else {

            cons = 0;
         }

         if (rem < cons){
            rem = cons;
         }
        }
      return rem;
    }
}