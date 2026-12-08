class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int a=0;
        if(nums.length<3 && nums.length!=0){
            a=nums[nums.length-1];
        }
        else{
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(!al.contains(nums[i])){
                al.add(nums[i]);
            }
        }
         if(al.size()<3){
            a=al.get(al.size()-1);
        }
        else{
            a=al.get(al.size()-3);
        }
        }
        return a;
    }
}