import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        TreeSet<Integer> set = new TreeSet<>();
        ArrayList<int[]> intervals = new ArrayList<>();

        for (int x : arr) {
            Integer lower = set.lower(x);
            Integer higher = set.higher(x);

            if (lower != null && higher != null) {
                int l = Arrays.binarySearch(sorted, lower);
                int r = Arrays.binarySearch(sorted, higher);

                intervals.add(new int[]{l, r - 1});
            }

            set.add(x);
        }

        intervals.sort((a, b) -> Integer.compare(a[1], b[1]));

        int cuts = 0;
        int lastCut = -1;

        for (int[] interval : intervals) {
            if (lastCut < interval[0]) {
                lastCut = interval[1];
                cuts++;
            }
        }

        return cuts + 1;
    }
}