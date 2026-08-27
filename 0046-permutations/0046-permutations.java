class Solution {
    int i = 1;
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ls = new ArrayList<>();
        ls.add(new ArrayList<>());
        for(int n: nums) {
            List<List<Integer>> ls1 = new ArrayList<>();
            for(List<Integer> p : ls) {
                for(int i=0; i<p.size()+1; i++) {
                    List<Integer> p1 = new ArrayList<>(p);
                    p1.add(i,n);
                    ls1.add(p1);
                }
            }
            ls = ls1;
        }
        return ls;
    }
}