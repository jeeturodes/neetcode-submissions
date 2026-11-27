class Solution {
    public int[] topKFrequent(int[] nums, int k) {
                if(nums==null || nums.length == 0 || k<1)
            return new int[]{};

         return Arrays.stream(nums)
                .boxed()
                .collect(Collectors.groupingBy(java.util.function.Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .sorted(Comparator.comparingLong(Map.Entry<Integer, Long>::getValue).reversed())
                 .limit(k)
                 .mapToInt(Map.Entry::getKey)
                 .toArray();
    }

}
