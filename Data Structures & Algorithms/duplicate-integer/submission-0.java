class Solution {
    public boolean hasDuplicate(int[] nums) {
        if(nums == null || nums.length == 0)
            return false;

        return Arrays.stream(nums)
                    .boxed()
                    .collect(Collectors.groupingBy(java.util.function.Function.identity(),
                    Collectors.counting()))
                    .values()
                    .stream()
                    .anyMatch(value->value>1);
    }
}