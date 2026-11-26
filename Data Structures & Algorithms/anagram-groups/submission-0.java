class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs == null || strs.length == 0)
            return List.of();
        return new ArrayList(Arrays.stream(strs)
                     .collect(Collectors.groupingBy(x->sortedString(x)))
                     .values());
    }

    public String sortedString(String str) {
        if(str==null || str.equals(""))
            return str;
        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        return String.valueOf(chars);
    }
}
