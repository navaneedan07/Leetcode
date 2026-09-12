class Solution {
    HashMap<Integer,List<Integer>> map;
    HashMap<Integer,HashSet<Integer>> courses;
    HashSet<Integer> dfs(int i) {
        if(courses.containsKey(i))
            return courses.get(i);
        HashSet<Integer> set = new HashSet<>();
        for(int c : map.get(i)) {
            set.addAll(dfs(c));
        }
        set.add(i);
        courses.put(i,set);
        return set;
    }
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        map = new HashMap<>();
        courses = new HashMap<>();
        for(int i=0; i<numCourses; i++) {
            map.put(i,new ArrayList<>());
        }
        for(int[] pre : prerequisites) {
            map.get(pre[0]).add(pre[1]);
        }
        for(int i=0; i<numCourses; i++) {
            dfs(i);
        }
        List<Boolean> ans = new ArrayList<>();
        for(int[] q : queries) {
            ans.add(courses.containsKey(q[0]) && courses.get(q[0]).contains(q[1]));
        }
        return ans;
    }
}