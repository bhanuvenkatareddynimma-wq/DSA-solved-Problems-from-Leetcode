class Solution {
    public int[] separateDigits(int[] nums) {
        String s="";
        for(int i=0;i<nums.length;i++){
            s=s+Integer.toString(nums[i]);
        }
        int a[]=new int[s.length()];
        for(int i=0;i<a.length;i++){
            String d=""+s.charAt(i);
            a[i]=Integer.parseInt(d);
        }
        return a;
    }
}