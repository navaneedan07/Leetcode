class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] cars = new int[position.length][2];
        for(int i=0; i<position.length; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        Arrays.sort(cars,(a,b)->a[0]-b[0]);
        Stack<Double> st = new Stack<>();
        int fleet = 0;
        st.push((double)(target-cars[cars.length-1][0])/cars[cars.length-1][1]);
        for(int i = cars.length-2; i>=0; i--) {
            double time = (double)(target-cars[i][0])/cars[i][1];
            if(time > st.peek()) {
                st.push(time);
            }
        }
        return st.size();
    }
}

// fleet = 0
// Stack =[]
// 0 3 5 8 10
// 1 3 1 4 2

// Reverse Order:

// 5.
// (12-10)/2 = 1s
// Stack = [1]

// 4.
// (12-8)/4 = 1s

// 3.
// (12-5)/1 = 7s
// Stack = [1,7]

// 2.
// (12-3)/3 = 3s

// 1.
// (12-0)/1 = 12s
// Stack = [1,7,12]

// fleet = Stack.size() =  3