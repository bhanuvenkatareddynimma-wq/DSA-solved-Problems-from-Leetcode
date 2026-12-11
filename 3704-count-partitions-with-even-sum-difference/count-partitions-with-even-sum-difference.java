class Solution {
    public int countPartitions(int[] nums) {
        int s=0,k=0,l=0,m=0;
        for(int i=0;i<nums.length;i++){
            s=s+nums[i];
        }
        for(int i=0;i<nums.length-1;i++){
            l=l+nums[i];
            m=s-l;
            if((l-m)%2==0){
                k++;
            }
            }
        
        return k;
    }
}