class Solution {
    public int minPairSum(int[] nums) {
        int k=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length/2;i++){
            if(nums[i]+nums[nums.length-i-1]>k){
                k=nums[i]+nums[nums.length-i-1];
            }
        }
        return k;
    }
}