package restoreIPAddresses;

import java.util.ArrayList;
import java.util.List;

public class Solution {

    public static List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(String s, int index, List<String> parts, List<String> result) {

        if (parts.size() == 4) {
            if (index == s.length()) {
                result.add(String.join(".", parts));
            }
            return;
        }

        for (int len = 1; len <= 3 && index + len <= s.length(); len++) {

            String part = s.substring(index, index + len);

            if (part.length() > 1 && part.charAt(0) == '0') {
                continue;
            }

            int value = Integer.parseInt(part);
            if (value > 255) {
                continue;
            }

            parts.add(part);
            backtrack(s, index + len, parts, result);
            parts.remove(parts.size() - 1);
        }
    }

    public static void main(String[] args) {
        String s = "25525511135";
        System.out.println(restoreIpAddresses(s));
    }
}