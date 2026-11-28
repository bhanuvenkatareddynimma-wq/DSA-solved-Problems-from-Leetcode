class Solution {
    public boolean isPowerOfTwo(int n) {
        boolean a=false;
        for(int i=0;i<n;i++){
            if(Math.pow(2,i)<=n){
                if(Math.pow(2,i)==n){
                    a=true;
                }
            }
            else{
                break;
            }
        }
        return a;
    }
}