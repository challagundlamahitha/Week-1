
import java.util.HashMap;

class CountNumberOfBadPairs {
    public long countBadPairs(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        long goodPairs = 0;
        long n = nums.length;

        for (int i = 0; i < nums.length; i++) {

            int key = nums[i] - i;

            // Count previous good pairs
            goodPairs += map.getOrDefault(key, 0);

            // Update frequency
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        // Calculate total pairs
        long totalPairs = n * (n - 1) / 2;

        // Bad pairs = Total pairs - Good pairs
        return totalPairs - goodPairs;
    }

    public static void main(String[] args) {

        Solution obj = new Solution();

        int[] nums = {4, 1, 3, 3};

        System.out.println(obj.countBadPairs(nums));
    }
}
