package get_Sum;

public class Solution {

    public int getSum(int[] nums) {
        int n = nums.length;

        int[] t = new int[2 * n + 1];
        for (int i = 0; i < n; i++) {
            t[2 * i + 1] = nums[i];
        }

        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }

        int m = t.length;
        int[] d = new int[m];

        int l = 0, r = 0;
        int best = 0;

        for (int i = 0; i < m; i++) {
            int k = (i < r) ? Math.min(d[l + r - i], r - i) : 0;

            while (i - k - 1 >= 0 &&
                    i + k + 1 < m &&
                    t[i - k - 1] == t[i + k + 1]) {
                k++;
            }

            d[i] = k;

            if (i + k > r) {
                l = i - k;
                r = i + k;
            }

            int start = (i - k) / 2;
            best = Math.max(best, pre[start + k] - pre[start]);
        }

        return best;
    }
}