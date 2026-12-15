class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("C")){
                st.pop();
            }
            else if(operations[i].equals("D")){
               
                st.push(2*st.peek());
                
            }
            else if(operations[i].equals("+")){
                int a=st.get(st.size()-1)+st.get(st.size()-2);
                st.push(a);
            }
            else{
                st.push(Integer.parseInt(operations[i]));
            }
        }
        int sm=0;
        for(int i=0;i<st.size();i++){
            sm=sm+st.get(i);
        }
        return sm;
    }
}