class FreqStack {
    HashMap<Integer, Integer> cnt;
    HashMap<Integer, Stack<Integer>> stacks;
    int maxCnt;
    public FreqStack() {
        cnt = new HashMap<>();
        stacks = new HashMap<>();
        maxCnt = 0;
    }
    
    public void push(int val) {
        cnt.put(val, cnt.getOrDefault(val,0)+1);
        if(cnt.get(val) > maxCnt) {
            stacks.put(cnt.get(val), new Stack<>());
            maxCnt = cnt.get(val);
        }
        stacks.get(cnt.get(val)).push(val);
    }
    
    public int pop() {
        int ans = stacks.get(maxCnt).pop();
        cnt.put(ans, cnt.get(ans)-1);
        if(stacks.get(maxCnt).isEmpty())
            maxCnt--;
        return ans;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */