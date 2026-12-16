class Solution {
    public int[] rearrangeArray(int[] nums) {
        int arr[]=new int[nums.length];
        int m=0,n=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=0){
                arr[m]=nums[i];
                m=m+2;
            }
            else{
                arr[n]=nums[i];
                n=n+2;
            }
        }
        return arr;
    }
}