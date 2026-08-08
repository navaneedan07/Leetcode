class MinStack {
    Stack<Integer> st;
    Stack<Integer> minSt;
    int min;
    public MinStack() {
        st = new Stack<>();
        minSt = new Stack<>();
        min = Integer.MAX_VALUE;
    }
    
    public void push(int value) {
        st.push(value);
        min = Math.min(value,min);
        minSt.push(min);
    }
    
    public void pop() {
        st.pop();
        minSt.pop();
        if(minSt.isEmpty()) min = Integer.MAX_VALUE;
        else min = minSt.peek();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minSt.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */