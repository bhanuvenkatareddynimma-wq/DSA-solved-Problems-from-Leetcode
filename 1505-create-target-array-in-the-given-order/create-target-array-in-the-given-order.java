class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
    int t[]=new int[nums.length];
        ArrayList<Integer> al=new ArrayList<>();
        int c=0;
        for(int i=0;i<nums.length;i++){
            al.add(index[i],nums[i]);
            
        }
        for(int i=0;i<t.length;i++){
            t[i]=al.get(i);
        
        //System.out.println(t[i]);
        }
        return t;
    }
}