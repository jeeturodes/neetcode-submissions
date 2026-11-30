class Solution {
    public int pivotIndex(int[] nums) {
        if(nums == null || nums.length==0)
            return -1;
        long leftSum=0;
        long totalSum = 0;
        long rightSum=0;
        for(int num : nums) {
            totalSum += num;
        }
        if(leftSum ==totalSum-nums[0])
            return 0;

        for(int i=1; i<nums.length; i++) {
            leftSum = leftSum + nums[i-1];
            rightSum = totalSum-leftSum-nums[i];
            if(leftSum == rightSum)
                return i;
        }
        return -1;
    }
}