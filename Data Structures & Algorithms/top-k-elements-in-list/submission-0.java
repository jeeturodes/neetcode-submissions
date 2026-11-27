class Solution {
    public int[] topKFrequent(int[] nums, int k) {
                if(nums==null || nums.length == 0 || k<1)
            return new int[]{};

        Map<Integer, Long> freuqencySortedByValueMap = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.groupingBy(java.util.function.Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparingLong(Map.Entry<Integer, Long>::getValue).reversed())
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (o,n)->o, LinkedHashMap::new));
        int[] topKFrequent = new int[k];
        int i=0;
        for(Map.Entry<Integer, Long> entry : freuqencySortedByValueMap.entrySet()) {
            if(i<k) {
                topKFrequent[i] = entry.getKey();
                i++;
            }
        }
        return topKFrequent;
    }

}
