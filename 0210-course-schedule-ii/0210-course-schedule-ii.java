class Solution {
    HashMap<Integer,List<Integer>> map;
    HashSet<Integer> visit;
    HashSet<Integer> cycle;
    List<Integer> ls;
    boolean dfs(int i) {
        if(cycle.contains(i))
            return false;
        if(visit.contains(i))
            return true;
        cycle.add(i);
        for(int pre : map.get(i)) {
            if(!dfs(pre))
                return false;
        }
        cycle.remove(i);
        visit.add(i);
        ls.add(i);
        return true;
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        map = new HashMap<>();
        visit = new HashSet<>();
        cycle = new HashSet<>();
        ls = new ArrayList<>();
        for(int i=0; i<numCourses; i++) {
            map.put(i,new ArrayList<>());
        }
        for(int[] pre : prerequisites) {
            map.get(pre[0]).add(pre[1]);
        }
        for(int i=0; i<numCourses; i++) {
            if(!dfs(i))
                return new int[]{};
        }
        int[] arr = new int[ls.size()];
        for(int i=0; i<arr.length; i++) {
            arr[i] = ls.get(i);
        }
        return arr;
    }
}