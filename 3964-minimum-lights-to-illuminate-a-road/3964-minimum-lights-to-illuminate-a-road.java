class Solution {
    public int minLights(int[] lights) {
        int res = 0;
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i=0; i<n; i++) {
            int v = lights[i];
            if(v > 0) {
                diff[Math.max(0,i-v)]++;
                diff[Math.min(n,i+v+1)]--;
            }
        }
        int streak = 0;
        int len = 0;
        for(int i=0; i<n; i++) {
            streak += diff[i];
            if(streak > 0) {
                res += (len+2)/3;
                len = 0;
            } else {
                len++;
            }
        }
        res += (len+2)/3;
        return res;
    }
}

//   0 0 0 2 0 0 0 3 0 0 0 0 1

// 0 0 1 0 0 1 -1 0 0 0 0 -1 1 -1

// 0 1 0 0 1 0 -1 0 0 0 0 0 0 0