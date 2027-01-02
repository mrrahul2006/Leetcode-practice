class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n=strs.length;
        StringBuilder sb=new StringBuilder();
        int minlen=strs[0].length();
        if(n==0)return "";
        if(n==1)return strs[0];
        for (int i = 1; i < n; i++) {
           if (strs[i].length() < minlen) {
                minlen = strs[i].length();
            }
        }   
        for(int i=0;i<minlen;i++){
            char ch=strs[0].charAt(i);
            for(int j=1;j<n;j++){
                if(ch!=strs[j].charAt(i)){
                    return sb.toString();
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna