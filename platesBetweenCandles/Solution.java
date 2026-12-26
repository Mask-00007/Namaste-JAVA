package platesBetweenCandles;

public class Solution {

    public int[] platesBetweenCandles(String s, int[][] queries) {
        int n = s.length();

        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + (s.charAt(i) == '*' ? 1 : 0);
        }

        int[] leftCandle = new int[n];
        int last = -1;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '|') {
                last = i;
            }
            leftCandle[i] = last;
        }

        int[] rightCandle = new int[n];
        last = -1;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '|') {
                last = i;
            }
            rightCandle[i] = last;
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int left = rightCandle[queries[i][0]];
            int right = leftCandle[queries[i][1]];

            if (left == -1 || right == -1 || left >= right) {
                ans[i] = 0;
            } else {
                ans[i] = prefix[right] - prefix[left];
            }
        }

        return ans;
    }
}