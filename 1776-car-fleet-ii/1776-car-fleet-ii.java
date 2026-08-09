class Solution {
    public double[] getCollisionTimes(int[][] cars) {
        double[] ans = new double[cars.length];
        Arrays.fill(ans,-1.0);
        Stack<Integer> st = new Stack<>();
        st.push(cars.length-1);
        for(int i=cars.length-1; i>=0; i--) {
            int pos = cars[i][0];
            int speed = cars[i][1];
            while(!st.isEmpty()) {
                int j=st.peek();
                int prevPos = cars[j][0];
                int prevSpeed = cars[j][1];
                if(speed <= prevSpeed) {
                    st.pop();
                    continue;
                }
                double time = (double)(prevPos-pos)/(speed - prevSpeed);
                if(ans[j]>0 && time > ans[j]) {
                    st.pop();
                }
                else {
                    ans[i] = time;
                    break;
                }
            }
            st.push(i);
        }
        return ans;
    }
}
