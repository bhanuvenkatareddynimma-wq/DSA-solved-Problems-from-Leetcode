class Solution {
    public int pivotInteger(int n) {
        int s=0,a=-1,b=n;
        for(int i=0;i<n;i++){
            s=s+i+1;
            
        }
        for(int i=0;i<n;i++){
            int l=n-i;
           System.out.println(s);
            System.out.println(b);
            if(s==b && s>=b){
                a=l;
                break;
            }
            s=s-l;
            b=b+n-(i+1);
            
        }
        return a;
    }
}