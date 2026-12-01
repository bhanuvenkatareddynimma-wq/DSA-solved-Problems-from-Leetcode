class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
       String s[]=text.split(" ");
        int k=0,c=0;
        for(int i=0;i<s.length;i++){
            k=0;
            for(int j=0;j<brokenLetters.length();j++){
                String h=""+brokenLetters.charAt(j);
                if(!s[i].contains(h)){
                    k++;
                }
                }
            if(brokenLetters.length()==k){
                c++;
            }
        }
        return c; 
    }
}