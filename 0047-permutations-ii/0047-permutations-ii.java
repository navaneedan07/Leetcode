class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ls = new ArrayList<>();
        ls.add(new ArrayList<>());
        for(int n: nums) {
            List<List<Integer>> ls1 = new ArrayList<>();
            HashSet<List<Integer>> set = new HashSet<>();
            for(List<Integer> p : ls) {
                for(int i=0; i<p.size()+1; i++) {
                    List<Integer> p1 = new ArrayList<>(p);
                    p1.add(i,n);
                    if(set.add(p1))
                        ls1.add(p1);
                }
            }
            ls = ls1;
        }
        return ls;
    }
}


// [[]]
// [1]
// [1,1]
// [1,1]-> Skip
// [2,1,1]
// [1,2,1]
// [1,1,2]