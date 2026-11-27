class Solution {
    public int[] topKFrequent(int[] nums, int k) {

         if(nums==null || nums.length == 0 || k<1)
            return new int[]{};

        Map<Integer, Integer> frequencyMap = Arrays
                .stream(nums)
                .boxed()
                .collect(Collectors.groupingBy(java.util.function.Function.identity(), Collectors.summingInt(e->1)));

        //adding numbers to indexes/frequency
        List<Integer> [] buckets = new List[nums.length + 1];
        for(Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if(buckets[entry.getValue()]==null) {
                buckets[entry.getValue()] = new ArrayList<>();  
            }
            buckets[entry.getValue()].add(entry.getKey());
        }
        
        //walking backwards
        int limit = 0;
        int[] topK = new int[k];
        for(int i = buckets.length-1; i>0 && limit<k; i--) {
            if(buckets[i] !=null) {
                List<Integer> bucket = buckets[i];
                for(Integer num : bucket) {
                    topK[limit] = num;
                    limit++;
                     if(limit==k)
                        return topK;
                }
            }
        }
        return topK;
    }

}
