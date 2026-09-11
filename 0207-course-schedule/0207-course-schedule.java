class Solution {
    HashMap<Integer,List<Integer>> map;
    HashSet<Integer> visit;
    boolean dfs(int i) {
        if(visit.contains(i))
            return false;
        visit.add(i);
        for(int c: map.get(i)) {
            if(!dfs(c))
                return false;
        }
        visit.remove(i);
        map.put(i,new ArrayList<>());
        return true;
    }
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        map = new HashMap<>();
        visit = new HashSet<>();
        for(int i=0; i<numCourses; i++) {
            map.put(i,new ArrayList<>());
        }
        for(int[] pre : prerequisites) {
            map.get(pre[0]).add(pre[1]);
        }
        for(int i=0; i<numCourses; i++) {
            if(!dfs(i))
                return false;
        }
        return true;
    }
}