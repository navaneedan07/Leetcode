class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<operations.length; i++) {
            int val = 0;
            if(operations[i].equals("+")) {
                int n1=st.pop();
                int n2= st.peek();
                st.push(n1);
                val = n1+n2;
                st.push(val);
            }
            else if(operations[i].equals("D")) {
                val = st.peek()*2;
                st.push(val);
            }
            else if(operations[i].equals("C")) {
                st.pop();
            }
            else {
                val = Integer.parseInt(operations[i]);
                st.push(val);
            }
            
        }
        int sum=0;
        while(!st.isEmpty()) {
            sum+=st.pop();
        }
        return sum;
    }
}