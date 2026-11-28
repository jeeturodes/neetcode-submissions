class Solution {
    //no mutating of existing array
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[][]{};
        }

        // 2. Defensive validation: ensure every row is non-null and has length 2
        for (int[] interval : intervals) {
            if (interval == null || interval.length != 2) {
                throw new IllegalArgumentException("Each interval must contain exactly 2 elements.");
            }
        }

        // 3. Sort intervals by start time (index 0) in ascending order
        Arrays.sort(intervals, Comparator.comparingInt((int[] a) -> a[0]));

        // 4. Merge overlapping intervals
        List<int[]> merged = new ArrayList<>();
        int[] currentInterval = intervals[0];
        merged.add(currentInterval);

        for (int i = 1; i < intervals.length; i++) {
            int[] nextInterval = intervals[i];

            // Overlap condition: next start <= current end
            if (nextInterval[0] <= currentInterval[1]) {
                // Merge in-place by updating the end time to the maximum of both
                currentInterval[1] = Math.max(currentInterval[1], nextInterval[1]);
            } else {
                // No overlap: move pointer to nextInterval and add to result list
                currentInterval = nextInterval;
                merged.add(currentInterval);
            }
        }

        // 5. Convert List<int[]> back to int[][]
        return merged.toArray(new int[merged.size()][]);

        //or
        //int[][] arr = new int[merged.size()][2];
        //for (int i = 0; i < merged.size(); i++) {
        //    arr[i] = merged.get(i); 
        //}

        //return arr;
    }
}
