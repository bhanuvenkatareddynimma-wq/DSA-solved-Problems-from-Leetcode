class Solution {
    public int smallestIndex(int[] nums) {
        int a=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<10 && nums[i]==i){
                a=i;
                break;
            }
            else{
                int s=0;
                int k=nums[i];
                while(k>0){
                    int r=k%10;
                    s=s+r;
                    k=k/10;
                }
                if(s==i){
                    a=i;
                    break;
                }
            }
        }
        return a;
    }
}