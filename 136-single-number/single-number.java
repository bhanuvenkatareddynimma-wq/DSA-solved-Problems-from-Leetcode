class Solution {
    public int singleNumber(int[] nums) {
       int n=0;
        Arrays.sort(nums);
        int i=0;
        if(nums.length==1){
            n=nums[0];
        }
        else{
        while(i<nums.length-1){
            if(nums[i]==nums[i+1]){
                i=i+2;
            }
            else{
                n=nums[i];
                i++;
            }
        }
         if( nums.length >2 && nums[nums.length-1]!=nums[nums.length-2] ){
            n=nums[nums.length-1];
        }
        }
        return n;
            }


}