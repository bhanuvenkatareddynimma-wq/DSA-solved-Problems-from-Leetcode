class Solution {
    public List<String> stringMatching(String[] words) {
        ArrayList<String> al=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words.length;j++){
                if(words[i].length()<words[j].length()){
                    if(words[j].contains(words[i]) && !al.contains(words[i])){
                        al.add(words[i]);
                        //break;
                    }
                }
            }
        }
        return al;
    }
}