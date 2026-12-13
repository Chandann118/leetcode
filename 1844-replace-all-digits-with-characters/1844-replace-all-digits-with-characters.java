class Solution {
    public String replaceDigits(String s) {
        var t = "";
        for (int i = 0; i < s.length(); i++)
            if (i % 2 == 0) t += s.charAt(i);
            else t += (char) (s.charAt(i-1) + s.charAt(i) - '0');
        return t;
    }
}