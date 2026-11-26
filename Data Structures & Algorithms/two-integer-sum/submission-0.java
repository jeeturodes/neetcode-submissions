class Solution {
    public int[] twoSum(int[] nums, int target) {
        if(nums == null || nums.length<2)
            return new int[]{};
        Map<Integer, Integer> numToIndices = new HashMap<>();
        for(int i=0; i<nums.length; i++) {
            if(numToIndices.containsKey(target-nums[i])){
                return new int[]{numToIndices.get(target-nums[i]), i};
            } else {
                numToIndices.put(nums[i], i);
            }
        }
        return new int[]{};
    }
}
