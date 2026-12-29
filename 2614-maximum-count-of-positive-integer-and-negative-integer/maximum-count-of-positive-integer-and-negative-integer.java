class Solution {
    public int maximumCount(int[] nums) {
        int c1=0,c2=0,k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                c1++;
            }
            else if(nums[i]<0){
                c2++;
            }
        }
        k=c2;
        if(c1>c2){
            k=c1;
        }
        return k;
    }
}