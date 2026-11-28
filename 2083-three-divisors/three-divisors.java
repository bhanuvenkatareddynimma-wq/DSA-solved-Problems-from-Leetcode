class Solution {
    public boolean isThree(int n) {
        boolean a=false;
        int c=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                c++;
            }
        }
        if(c==3){
            a=true;
        }
        return a;
    }
}