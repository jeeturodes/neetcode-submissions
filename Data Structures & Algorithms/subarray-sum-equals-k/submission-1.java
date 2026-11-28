class Solution {
    public int subarraySum(int[] nums, int k) {
        if(nums == null || nums.length == 0)
            return 0;
         // Key: prefixSum, Value: how many times this prefixSum has occurred so far
        Map<Integer, Integer> prefixCount = new HashMap<>();
        
        // Base case: a prefix sum of 0 occurs once before we process any elements
        prefixCount.put(0, 1);

        int count = 0;
        int currentSum = 0;

        for (int num : nums) {
            currentSum += num;

            // Check if (currentSum - k) has been seen before
            int neededPrefix = currentSum - k;
            if (prefixCount.containsKey(neededPrefix)) {
                count += prefixCount.get(neededPrefix);
            }

            // Record the current prefixSum in the map
            prefixCount.put(currentSum, prefixCount.getOrDefault(currentSum, 0) + 1);
        }

        return count;
    }
}