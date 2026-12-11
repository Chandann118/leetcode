class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        int[] suf = new int[n + 1];
        Arrays.fill(suf, -1);
        suf[n] = m;
        for (int i = n - 1; i >= 0; i--) {
            if (suf[i + 1] == -1) break;
            int j = suf[i + 1] - 1;
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            suf[i] = j;
        }

        int pre = 0;
        for (int i = 0; i < n; i++) {
            if (pre < suf[i + 1]) return true;
            while (pre < m && t.charAt(pre) != s.charAt(i)) pre++;
            if (pre == m) break;
            pre++;
        }
        return false;
    }
}