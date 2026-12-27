
class Solution {
    public int[] bitonicArray(int n, int l, int r) {

        // Difference between maximum and minimum values
        int d = r - l;

        // Check whether a valid sequence is possible
        if (n > 2 * d + 1) {
            return new int[]{-1};
        }

        // Minimum possible length of increasing part
        int k = Math.max(2, n - d);

        int[] ans = new int[n];

        int index = 0;

        // Construct strictly increasing part
        int start = r - k + 1;

        for (int i = start; i <= r; i++) {
            ans[index++] = i;
        }

        // Construct strictly decreasing part
        for (int i = r - 1; index < n; i--) {
            ans[index++] = i;
        }

        return ans;
    }
}
