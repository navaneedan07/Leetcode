class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()) return false;
        int[] s1Freq = new int[26];
        int[] s2Freq = new int[26];
        Arrays.fill(s1Freq,0);
        Arrays.fill(s2Freq,0);
        for(int i=0; i<s1.length(); i++) {
            s1Freq[s1.charAt(i)-'a']++;
            s2Freq[s2.charAt(i)-'a']++;
        }
        int match = 0;
        for(int i=0; i<26; i++) {
            if(s1Freq[i]==s2Freq[i])
                match++;
        }
        int l=0;
        for(int r=s1.length(); r<s2.length(); r++) {
            if(match == 26)
                return true;
            int ind = s2.charAt(r)-'a';
            s2Freq[ind]++;
            if(s1Freq[ind]==s2Freq[ind]) {
                match++;
            }
            else if(s1Freq[ind]+1 == s2Freq[ind]) {
                match--;
            }
            ind = s2.charAt(l)-'a';
            s2Freq[ind]--;
            if(s1Freq[ind]==s2Freq[ind]) {
                match++;
            }
            else if(s1Freq[ind]-1 == s2Freq[ind]) {
                match--;
            }
            l++;
        }
        return match==26;
    }
}