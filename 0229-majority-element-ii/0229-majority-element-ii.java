class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            if(map.size()>2) {
                HashMap<Integer,Integer> temp = new HashMap<>();
                for(int key: map.keySet()) {
                    temp.put(key,map.get(key)-1);
                    if(temp.get(key)==0)
                        temp.remove(key);
                }
                map = temp;
            }
        }
        List<Integer> ls = new ArrayList<>();
        HashMap<Integer,Integer> cnt = new HashMap<>();
        for(int num : nums) {
            if(map.containsKey(num))
                cnt.put(num, cnt.getOrDefault(num, 0) + 1);
        }
        for(int i: cnt.keySet()) {
            if(cnt.get(i)>nums.length/3)
                ls.add(i);
        }
        return ls;
    }
}