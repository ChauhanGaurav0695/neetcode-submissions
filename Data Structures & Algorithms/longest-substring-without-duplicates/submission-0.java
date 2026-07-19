class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] freq  = new char[256];

        int i = 0;
        int j=0;
        int maxLen = 0;

        while(j<s.length()){
            char ch = s.charAt(j);
            
            freq[ch]++;

            while(i<j && freq[ch]>1){
                freq[s.charAt(i)]--;
                i++;
            }
            
            if(j-i+1 > maxLen){
                maxLen = j-i+1;
            }
            j++;
        }

        return maxLen;
    }
}
