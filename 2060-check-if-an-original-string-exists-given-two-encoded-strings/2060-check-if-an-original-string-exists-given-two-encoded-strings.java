class Solution {
    HashMap<String, Boolean> dp = new HashMap<>();

    boolean solve(int i, int j, int diff, String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (dp.containsKey(key)) {
            return dp.get(key);
        }

        boolean ans = false;

        // Process digits from s1
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < n && k < i + 3 &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(k + 1, j, diff + num, s1, s2)) {
                    ans = true;
                    break;
                }
            }
        }

        // Process digits from s2
        if (!ans && j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < m && k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(i, k + 1, diff - num, s1, s2)) {
                    ans = true;
                    break;
                }
            }
        }

        // s1 has unmatched characters
        if (!ans && diff > 0 && j < m &&
            Character.isLetter(s2.charAt(j))) {

            ans = solve(i, j + 1, diff - 1, s1, s2);
        }

        // s2 has unmatched characters
        if (!ans && diff < 0 && i < n &&
            Character.isLetter(s1.charAt(i))) {

            ans = solve(i + 1, j, diff + 1, s1, s2);
        }

        // Both are balanced: match visible letters
        if (!ans && diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            ans = solve(i + 1, j + 1, diff, s1, s2);
        }

        dp.put(key, ans);

        return ans;
    }

    public boolean possiblyEquals(String s1, String s2) {
        dp.clear();
        return solve(0, 0, 0, s1, s2);
    }
}