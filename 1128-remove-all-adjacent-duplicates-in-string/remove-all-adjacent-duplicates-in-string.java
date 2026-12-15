class Solution {
    public String removeDuplicates(String s) {
         Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }
            else{
                if(st.peek()==s.charAt(i)){
                    st.pop();
                }
                else{
                    st.push(s.charAt(i));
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