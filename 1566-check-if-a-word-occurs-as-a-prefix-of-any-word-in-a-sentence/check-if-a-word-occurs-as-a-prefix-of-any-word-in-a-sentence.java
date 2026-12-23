class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        int k=-1;
        String s[]=sentence.split(" ");
        for(int i=0;i<s.length;i++){
            if(s[i].length()>=searchWord.length()){
                if((s[i].substring(0,searchWord.length())).equals(searchWord)){
                    k=i+1;
                    break;
                }
            }
        }
        return k;
    }
}