class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int boats = 0;
        Arrays.sort(people);
        int l=0;
        for(int r=people.length-1; r>=l;r--) {
            if(people[l]+people[r]<=limit) {
                boats++;
                l++;
            }
            else {
                boats++;
            }
        }
        return boats;
    }
}