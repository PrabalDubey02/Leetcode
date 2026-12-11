class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        if (n > t.length()) return false;

        int i = 0, j = 0;

        for (char ch : t.toCharArray()) {

            if (j < n && s.charAt(j) == ch) {
                j++;
            }

            j = Math.max(j, i + 1);

            if (i < n && s.charAt(i) == ch) {
                i++;
            }

            if (j == n) return true;
        }

        return false;
    }
}