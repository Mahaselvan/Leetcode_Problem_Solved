class Solution {
    public int majorityElement(int[] nums) {
   int can=0;
   int count=0;
   for(int a:nums){
    if(count==0){
        can=a;
    }
    if(can==a){
        count++;
    }
    else count--;

   }
   return can;
    }
}