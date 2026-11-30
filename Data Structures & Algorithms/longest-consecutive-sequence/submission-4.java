class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length==0)
            return 0;
        int maxSeq= 1;
        Set<Integer> numsSet = new HashSet<>();
        for(int i : nums) {
            numsSet.add(i);
        }
        
        for(int i : numsSet) {
            if(!numsSet.contains(i-1)) {
                int currentNum = i;
                int currentCount = 1;
                while(numsSet.contains(currentNum+1)) {
                    currentNum++;
                    currentCount++;
                }
                maxSeq = Math.max(maxSeq, currentCount);
            }
        }

        return maxSeq;
    }
}
