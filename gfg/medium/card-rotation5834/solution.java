
class Solution {

    public ArrayList<Integer> rotation(int n) {

        int[] bit = new int[n + 1];

        // Mark all positions as empty
        for (int i = 1; i <= n; i++) {
            update(bit, i, 1);
        }

        ArrayList<Integer> ans = new ArrayList<>(
            Collections.nCopies(n, 0)
        );

        int pos = 0;

        for (int k = 1; k <= n; k++) {

            int remaining = n - k + 1;

            pos = (pos + k) % remaining;

            int index = findKth(bit, pos + 1);

            ans.set(index - 1, k);

            update(bit, index, -1);
        }

        return ans;
    }

    void update(int[] bit, int i, int val) {

        while (i < bit.length) {
            bit[i] += val;
            i += i & -i;
        }
    }

    int findKth(int[] bit, int k) {

        int idx = 0;

        int step = Integer.highestOneBit(bit.length - 1);

        while (step > 0) {

            int next = idx + step;

            if (next < bit.length && bit[next] < k) {
                idx = next;
                k -= bit[next];
            }

            step /= 2;
        }

        return idx + 1;
    }
}
