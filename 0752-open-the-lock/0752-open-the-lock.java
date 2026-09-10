class Solution {
    public int openLock(String[] deadends, String target) {
        Queue<String> q = new LinkedList<>();
        q.offer("0000");
        HashSet<String> set = new HashSet<>();
        Collections.addAll(set,deadends);
        if(set.contains("0000"))
            return -1;
        int turns = 0;
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i=0; i<size; i++) {
                String lock = q.poll();
                if(lock.equals(target))
                    return turns;
                int j=4;
                List<String> ls = new ArrayList<>();
                while(j != 0) {
                    int x = Integer.parseInt(String.valueOf(lock.charAt(j-1)));
                    String t1 = lock.substring(0,j-1)+Integer.toString((x+1)%10)+lock.substring(j);
                    String t2 = lock.substring(0,j-1)+Integer.toString((x-1+10)%10)+lock.substring(j);
                    ls.add(t1);
                    ls.add(t2);
                    j--;
                }
                for(String s : ls) {
                    if(!set.contains(s)) {
                        set.add(s);
                        q.offer(s);
                    }
                }
            }
            turns++;
        }
        return -1; 
    }
}