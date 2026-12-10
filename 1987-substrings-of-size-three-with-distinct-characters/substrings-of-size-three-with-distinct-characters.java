class Solution {
    public int countGoodSubstrings(String s) {
        String ss="";
        int c=0,k=0;
        for(int i=0;i<s.length()-2;i++){
            ss="";
            c=0;
            for(int j=i;j<i+3;j++){
                String s1=""+s.charAt(j);
                if(!ss.contains(s1)){
                    ss=ss+s1;
                    c++;
                }
            }
            if(c==3){
                k++;
            }

        }
        return k;
    }
}