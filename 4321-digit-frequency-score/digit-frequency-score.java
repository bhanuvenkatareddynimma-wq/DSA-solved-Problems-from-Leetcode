class Solution {
    public int digitFrequencyScore(int n) {
        int sm=0;
        int c=0;
        String k="";
        String s=Integer.toString(n);
        for(int i=0;i<s.length();i++){
            c=0;
            if(!k.contains(""+s.charAt(i))){
                k=k+s.charAt(i);
            for(int j=0;j<s.length();j++){
                if(s.charAt(i)==s.charAt(j)){
                    c=c+1;
                }
            }
            sm=sm+(c*Integer.parseInt(""+s.charAt(i)));
            }
        }
        return sm;
    }
}