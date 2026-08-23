class Solution {
    public List<Boolean> camelMatch(String[] queries, String pattern) {
        List<Boolean> ls = new ArrayList<>();
        for(String query : queries) {
            int n = query.length();
            int m = pattern.length();
            boolean isCamelCase = true;
            int j=0,k=0;
            while(j<n && k<m) {
                if(!Character.isUpperCase(query.charAt(j)) && query.charAt(j)!=pattern.charAt(k)) {
                    j++;
                }
                else if(Character.isUpperCase(query.charAt(j)) && query.charAt(j)!=pattern.charAt(k)) {
                    isCamelCase = false;
                    break;
                }
                else {
                    k++;
                    j++;
                }
            }
            if(k!=m) isCamelCase = false;
            if(isCamelCase) {
                for(int x=j; x<n; x++) {
                    if(Character.isUpperCase(query.charAt(x))) {
                        isCamelCase = false;
                        break;
                    }
                }
            }
            ls.add(isCamelCase);
        }
        return ls;
    }
}