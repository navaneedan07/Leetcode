class Solution {
    public int countCollisions(String directions) {
        Stack<Character> st = new Stack<>();
        int count = 0;
        for(int i=0; i<directions.length(); i++) {
            char ch = directions.charAt(i);
            while(!st.isEmpty() && ch!='R') {
                if(ch == 'L') {
                    if(st.peek()=='R')
                        count+=2;
                    else {
                        count++;
                    }
                    ch = 'S';
                }
                else {
                    if(st.peek()=='R')
                        count+=1;
                }
                st.pop();
            }
            if(ch!='L')
                st.push(ch);
        }
        return count;
    }
}