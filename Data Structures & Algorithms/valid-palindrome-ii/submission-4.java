class Solution {
    public boolean validPalindrome(String s) {
        int L = 0, R = s.length() - 1;
        while (L < R) {
            if (s.charAt(L) != s.charAt(R)) {
                return isPal(s, L + 1, R) || isPal(s, L, R - 1);
            }
            L++;
            R--;
        }
        return true;
    }

    private boolean isPal(String s, int L, int R) {
        while (L < R) {
            if (s.charAt(L) != s.charAt(R)) return false;
            L++;
            R--;
        }
        return true;
    }
}