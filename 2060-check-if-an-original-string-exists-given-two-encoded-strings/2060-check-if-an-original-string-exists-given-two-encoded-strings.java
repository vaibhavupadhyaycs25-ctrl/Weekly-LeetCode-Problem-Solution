class Solution {
    private interface Next {
        boolean test(int end, int value);
    }

    private char[] s1, s2;
    private boolean[][][] failed;  

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1.toCharArray();
        this.s2 = s2.toCharArray();
        failed = new boolean[s1.length() + 1][s2.length() + 1][2000];
        return solve(0, 0, 0);
    }

    private boolean isDigit(char[] s, int i) {
        return i < s.length && Character.isDigit(s[i]);
    }

    private boolean anyNumber(char[] s, int i, Next next) {  
        for (int v = 0; isDigit(s, i);) {
            v = v * 10 + s[i++] - '0';
            if (next.test(i, v))
                return true;
        }
        return false;
    }

    private boolean solve(int i, int j, int d) {  
        if (i == s1.length && j == s2.length)
            return d == 0;
        if (failed[i][j][d + 1000])
            return false;
        failed[i][j][d + 1000] = true; 

        if (isDigit(s1, i))
            return anyNumber(s1, i, (k, v) -> solve(k, j, d + v));
        if (isDigit(s2, j))
            return anyNumber(s2, j, (k, v) -> solve(i, k, d - v));
        if (d < 0)
            return i < s1.length && solve(i + 1, j, d + 1); 
        if (d > 0)
            return j < s2.length && solve(i, j + 1, d - 1);
        return i < s1.length && j < s2.length && s1[i] == s2[j] && solve(i + 1, j + 1, 0); 
    }
}