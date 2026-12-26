package shiftingLetters;

public class Solution {

    public String shiftingLetters(String s, int[] shifts) {
        char[] chars = s.toCharArray();

        long totalShift = 0;

        for (int i = shifts.length - 1; i >= 0; i--) {
            totalShift = (totalShift + shifts[i]) % 26;

            int current = chars[i] - 'a';
            current = (int) ((current + totalShift) % 26);

            chars[i] = (char) ('a' + current);
        }

        return new String(chars);
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        String s = "abc";
        int[] shifts = {3, 5, 9};

        System.out.println(sol.shiftingLetters(s, shifts));
    }
}