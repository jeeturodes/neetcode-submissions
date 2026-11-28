class Solution {
    public int subarraySum(int[] nums, int k) {
        if(nums == null || nums.length == 0)
            return 0;
        int count = 0;
        int currentSum = 0;
        Map<Integer, Integer> prefixSumMap = new HashMap<>();
        prefixSumMap.put(0,1);

        for(int i=0; i<nums.length; i++) {
            currentSum += nums[i];
            int prefixKey = currentSum - k;
            if(prefixSumMap.containsKey(prefixKey)) {
                count += prefixSumMap.get(prefixKey);
            }
            prefixSumMap.put(currentSum, prefixSumMap.getOrDefault(currentSum, 0) +1);
        } 
        return count;
    }
}