class Solution {
    public String capitalizeTitle(String title) {
        title=title.toLowerCase();
        String st="";
        String s[]=title.split(" ");
        for(int i=0;i<s.length;i++){
            String sk=s[i];
            if(s[i].length()>2){
                sk=(""+s[i].charAt(0)).toUpperCase()+s[i].substring(1);
            }
            st=st+sk+" ";
        }
        st=st.strip();
        return st;
    }
}