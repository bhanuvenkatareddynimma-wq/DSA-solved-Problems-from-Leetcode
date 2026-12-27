class Solution {
    public char repeatedCharacter(String s) {
        char st='a';
        for(int i=0;i<s.length();i++){
            if((s.substring(0,i)).contains(""+s.charAt(i))){
                st=s.charAt(i);
                break;
            }
        }
        return st;
    }
}