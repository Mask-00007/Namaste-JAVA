package Make_Sum_Divisible_by_P;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public int minSubarray(int[] nums, int p) {
        long total = 0;

        for (int num : nums) {
            total += num;
        }

        int rem = (int) (total % p);

        if (rem == 0) {
            return 0;
        }

        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        long prefix = 0;
        int ans = nums.length;

        for (int i = 0; i < nums.length; i++) {
            prefix = (prefix + nums[i]) % p;

            int current = (int) prefix;
            int target = (current - rem + p) % p;

            if (map.containsKey(target)) {
                ans = Math.min(ans, i - map.get(target));
            }

            map.put(current, i);
        }

        return ans == nums.length ? -1 : ans;
    }
}