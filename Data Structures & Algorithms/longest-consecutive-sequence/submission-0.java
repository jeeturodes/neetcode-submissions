class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums == null || nums.length==0)
            return 0;
        int maxSeq= 1;
        int currentCount = 1;
        TreeSet<Integer> sortedNums = new TreeSet<>();
        for(int num : nums) {
            sortedNums.add(num);
        }
        List<Integer> sortedNumsList = new ArrayList<>(sortedNums);
        for(int i=1 ; i<sortedNumsList.size(); i++) {
            if(sortedNumsList.get(i) - sortedNumsList.get(i-1) == 1L) {
                currentCount += 1;
            } else {
                if(currentCount > maxSeq) {
                    maxSeq = currentCount;
                }
                currentCount = 1;
            }   
        }
        return Math.max(maxSeq, currentCount);
    }
}
