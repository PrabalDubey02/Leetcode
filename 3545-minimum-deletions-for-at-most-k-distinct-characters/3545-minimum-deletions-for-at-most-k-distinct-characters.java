import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        int ans = 0;

        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }

        for (int f : freq) {
            if (distinct <= k) {
                break;
            }

            if (f > 0) {
                ans += f;
                distinct--;
            }
        }

        return ans;
    }

}