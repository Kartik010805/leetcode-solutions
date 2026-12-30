class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();

        int[] p = new int[2 * n + 1];

        int center = 0;
        int right = 0;

        int maxLen = 0;
        int centerIndex = 0;

        for (int i = 0; i < 2 * n + 1; i++) {

            int mirror = 2 * center - i;

            if (i < right) {
                p[i] = Math.min(right - i, p[mirror]);
            }

            while (i + p[i] + 1 < 2 * n + 1 &&
                   i - p[i] - 1 >= 0 &&
                   getChar(s, i + p[i] + 1) ==
                   getChar(s, i - p[i] - 1)) {

                p[i]++;
            }

            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }

            if (p[i] > maxLen) {
                maxLen = p[i];
                centerIndex = i;
            }
        }

        int start = (centerIndex - maxLen) / 2;

        return s.substring(start, start + maxLen);
    }

    private char getChar(String s, int index) {
        if (index % 2 == 0) {
            return '#';
        }

        return s.charAt(index / 2);
    }
}