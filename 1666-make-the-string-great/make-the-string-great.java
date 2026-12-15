class Solution {
    public String makeGood(String s) {
        Stack<String> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            String l=""+s.charAt(i);
            if(st.isEmpty()){
                st.push(l);
            }
            else{
                if(st.peek().equals(l.toLowerCase()) && !st.peek().equals(l)&& Character.isLowerCase((st.peek()).charAt(0)) || st.peek().equals(l.toUpperCase()) && !st.peek().equals(l)&& Character.isUpperCase((st.peek()).charAt(0))){
                st.pop();
                }
                else{
                    st.push(l);
                }
            }
        }
        s="";
        for(int i=0;i<st.size();i++){
            s=s+st.get(i);
        }
        return s;
    }
}