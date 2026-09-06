class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord)) {
            return 0;
        }
        wordList.add(beginWord);
        Map<String, List<String>> adj = new HashMap<>();
        List<String> ls = new ArrayList<>();
        for(String word: wordList) {
            for(int i=0; i<word.length(); i++) {
                String pattern = word.substring(0,i)+"*"+word.substring(i+1);
                adj.computeIfAbsent(pattern,k->new ArrayList<>()).add(word);
            }
        }
        HashSet<String> set = new HashSet<>();
        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        int res = 1;
        while(!q.isEmpty()) {
            int size = q.size();
            for(int i=0; i<size; i++) {
                String word = q.poll();
                if(word.equals(endWord))
                    return res;
                for(int j=0; j<word.length(); j++) {
                    String pattern = word.substring(0,j)+"*"+word.substring(j+1);
                    for(String nei: adj.getOrDefault(pattern,new ArrayList<>())) {
                        if(!set.contains(nei)) {
                            set.add(nei);
                            q.offer(nei);
                        }
                    }
                }
            }
            res++;
        }
        return 0;
    }
}