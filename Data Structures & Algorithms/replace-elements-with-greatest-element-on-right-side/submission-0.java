class Solution {
    public int[] replaceElements(int[] arr) {
      int lasthighest = 0;  
      int current = 0;
   for(int i = arr.length - 1 ; i >= 0 ; i--){

    current = arr[i];
   arr[i] = lasthighest;
   if(lasthighest < current){
    lasthighest = current;
   }
     arr[arr.length - 1] = -1;
   }
       
    return arr;
    }
}