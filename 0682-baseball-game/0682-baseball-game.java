class Solution {
    public int calPoints(String[] operations) {
        Stack <Integer> st = new Stack<>();
        int totalRes = 0;

        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("+")){
                int val1 = st.pop();
                int val2 = st.pop();
                int newV = val1 + val2;
                st.push(val2);
                st.push(val1);
                st.push(newV);
            }
            else if(operations[i].equals("C")){
                st.pop();
            }
            else if(operations[i].equals("D")){
                st.push(2 * st.peek());
            }else{
                st.push(Integer.parseInt(operations[i]));
            }
        }

        while(st.size() > 0){
            totalRes += st.pop();
        }
        return totalRes;
    }
}