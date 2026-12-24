class Solution {
    public boolean rotateString(String s, String goal) {
        boolean a=false;
        String st=""+s;
        for(int i=0;i<s.length();i++){
        st=""+st.substring(s.length()-1)+st.substring(0,s.length()-1);
            if(st.equals(goal)){
                a=true;
                break;
            }
        }
    return a;
    }
}