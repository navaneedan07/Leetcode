class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length];
        Arrays.fill(ans,0);
        Stack<int[]> st = new Stack<>();
        for(int i=0; i<temperatures.length; i++) {
            while(!st.isEmpty()) {
                int[] arr = st.peek();
                if(arr[0]<temperatures[i]) {
                    ans[arr[1]]=i-arr[1];
                    st.pop();
                }
                else
                    break;
            }
            int[] ls = {temperatures[i],i};
            st.push(ls);
        }
        return ans;
    }
}