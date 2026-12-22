
class Solution {
    public int[] pointCounts(int n, int[][] intervals) {

        int[] arr = new int[n + 1];

        for (int i = 0; i < intervals.length; i++) {

            int l = intervals[i][0];
            int r = intervals[i][1];
            int count = intervals[i][2];

            arr[l] += count;

            if (r + 1 < n) {
                arr[r + 1] -= count;
            }
        }

        for (int i = 1; i < n; i++) {
            arr[i] += arr[i - 1];
        }

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = arr[i];
        }

        return ans;
    }
}
