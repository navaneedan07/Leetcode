class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int i=0; i<asteroids.length; i++) {
            int a = asteroids[i];
            while(!st.isEmpty() && a<0 && st.peek()>0) {
                int diff = a+st.peek();
                if(diff<0)
                    st.pop();
                else if(diff>0) {
                    a=0;
                }
                else {
                    a=0;
                    st.pop();
                }
            }
            if(a!=0)
                st.push(a);
        }
        int[] arr = new int[st.size()];
        int i=0;
        for(int val: st) {
            arr[i++]=val;
        }
        return arr;
    }
}