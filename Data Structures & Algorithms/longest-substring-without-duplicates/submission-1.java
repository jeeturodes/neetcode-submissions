class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s==null || s.length()==0) {
            return 0;
        }
        int left=0;
        int maxLength=1;
        Set<Character> window = new HashSet<>();
        for(int right=0; right<s.length(); right++) {
            char currentChar = s.charAt(right);

            while(window.contains(currentChar)) {
                window.remove(s.charAt(left));
                left++;
            }
            window.add(currentChar);
            maxLength = Math.max(maxLength, right-left+1);
        }
        return maxLength;
    }
}
