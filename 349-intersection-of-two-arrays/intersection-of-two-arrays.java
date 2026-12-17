class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> al=new ArrayList<>();
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    if(!al.contains(nums2[j])){
                        al.add(nums2[j]);
                        
                    }
                }
            }
        }
        int b[]=new int[al.size()];
        for(int i=0;i<al.size();i++){
            b[i]=al.get(i);
        }
        return b;
    }
}