
class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {

        ArrayList<Integer> temp = new ArrayList<>();

        for (int num : arr) {

            int low = 0;
            int high = temp.size();

            // Find first element greater than num
            while (low < high) {

                int mid = low + (high - low) / 2;

                if (temp.get(mid) > num) {
                    high = mid;
                } 
                else {
                    low = mid + 1;
                }
            }

            if (low == temp.size()) {
                temp.add(num);
            } 
            else {
                temp.set(low, num);
            }
        }

        return temp.size();
    }
}
