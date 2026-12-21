class Solution {
    public int numberOfBeams(String[] bank) {
        int c=0,k=0,r=0;
       for(int i=0;i<bank.length;i++){
           String s=bank[i];
           if(s.contains("1")){
               c=0;
               for(int j=0;j<s.length();j++){
                   if(s.charAt(j)=='1'){
                       c=c+1;
                   }
               }
               if(k!=0){
               r=r+(c*k);
               }
               k=c;
           }
       }
       return r;
    }
}