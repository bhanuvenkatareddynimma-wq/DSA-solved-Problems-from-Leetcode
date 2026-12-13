class Solution {
    public boolean isSameAfterReversals(int num) {
        boolean a=true;
        if(num%10==0 && num!=0){
            a=false;
        }
        return a;
    }
}