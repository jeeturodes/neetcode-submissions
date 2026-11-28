class Solution {
    public int[][] merge(int[][] intervals) {
        if(intervals == null || intervals.length == 0)
            return new int[][]{};
        for(int[] interval : intervals) {
            if(interval == null || interval.length != 2) {
                throw new IllegalArgumentException("Each interval must contain exactly 2 elements.");
            }
        }

        //sory by 1st column
        Arrays.sort(intervals, Comparator.comparingInt((int[] a) -> a[0]));
        List<int[]> mergedList = new ArrayList<>();
        for(int i=0; i<intervals.length-1; i++) {
            int[] currentInterval = intervals[i];
            int[] nextInterval = intervals[i+1];
            if(currentInterval[1] >= nextInterval[0]) {
                nextInterval[0] = currentInterval[0];
                if(nextInterval[1] < currentInterval[1])
                    nextInterval[1] = currentInterval[1];
            } else {
                mergedList.add(currentInterval);
            }
        }
        mergedList.add(intervals[intervals.length-1]);
        return mergedList.toArray(new int[mergedList.size()][]);
    }
}
