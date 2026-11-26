class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs == null || strs.length == 0)
            return List.of();
        return new ArrayList(Arrays.stream(strs)
                     .collect(Collectors.groupingBy(this::buildFrequencyKey))
                     .values());
    }

    private String buildFrequencyKey(String str) {
        if(str == null || str.isEmpty())
            return str;
        int[] counts = new int[26];
        for(int i=0; i<str.length(); i++){
            counts[str.charAt(i) - 'a']++;
        }

        StringBuilder sb = new StringBuilder(56);
        for(int count : counts){
            sb.append("#");
            sb.append(count);
        }
        return sb.toString();
    }
}
