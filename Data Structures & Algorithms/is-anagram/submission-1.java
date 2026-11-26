class Solution {
    public boolean isAnagram(String s, String t) {
        if(s==null || t==null || s.length() != t.length())
            return false;
        if(sortString(s).equals(sortString(t)))
            return true;
        return false;

    }

    public String sortString(String str) {
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        return String.valueOf(chars);
    }
}
