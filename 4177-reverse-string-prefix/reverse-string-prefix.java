class Solution {
    public String reversePrefix(String s, int k) {
        String l="";
        String r="";
        for(int i=0;i<k;i++){
            l=l+s.charAt(i);
            r=s.charAt(i)+r;
        }
        s=r+s.substring(k,s.length());
        return s;
    }
}