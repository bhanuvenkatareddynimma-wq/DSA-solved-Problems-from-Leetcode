class Solution {
    public String replaceDigits(String s) {
        String s1="";
       for(int i=1;i<=s.length()-1;i=i+2){
           char b=s.charAt(i-1);
           int c=(int)(b);
           int n=Integer.parseInt(""+s.charAt(i));
           char d=(char)(c+n);
           s1=s1+s.charAt(i-1)+d;
       }
       if(s.length()>s1.length()){
            s1=s1+s.charAt(s.length()-1);
           }
        return s1; 
    }
}