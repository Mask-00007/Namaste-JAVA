package pointsThatIntersectWithCars;

import java.util.*;

public class Solution {
    public int numberOfPoints(List<List<Integer>> nums) {
        boolean[] covered = new boolean[101];

        for (List<Integer> car : nums) {
            int start = car.get(0);
            int end = car.get(1);

            for (int i = start; i <= end; i++) {
                covered[i] = true;
            }
        }

        int count = 0;
        for (boolean point : covered) {
            if (point) count++;
        }

        return count;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        List<List<Integer>> nums = Arrays.asList(
            Arrays.asList(3, 6),
            Arrays.asList(1, 5),
            Arrays.asList(4, 7)
        );

        System.out.println(sol.numberOfPoints(nums)); // 7
    }
}