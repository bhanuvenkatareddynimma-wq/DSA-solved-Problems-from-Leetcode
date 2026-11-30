class Solution {
    public String thousandSeparator(int n) {
         String s=Integer.toString(n);
        String s1="";
        if(s.length()>=4){
            int j=1;
            
            for(int i=s.length()-1;i>=0;i--){
                s1=s.charAt(i)+s1;
                
                if(i!=0 && j%3==0){
                s1="."+s1;
                }
            j++;
        }
        }
        else{
            s1=s;
        }
        return s1;
    }
}