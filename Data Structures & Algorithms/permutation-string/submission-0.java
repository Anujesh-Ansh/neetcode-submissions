class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq = new int[26];
        int distinct = 0;

        for (char c : s1.toCharArray()) {
            if (freq[c - 'a']++ == 0) {
                distinct++;
            }
        }

        int n = s1.length();

        for (int i = 0; i < s2.length(); i++) {
            int right = s2.charAt(i) - 'a';

            if (--freq[right] == 0) {
                distinct--;
            }

            if (i >= n) {
                int left = s2.charAt(i - n) - 'a';

                if (++freq[left] == 1) {
                    distinct++;
                }
            }

            if (distinct == 0) {
                return true;
            }
        }

        return false;
    }
}