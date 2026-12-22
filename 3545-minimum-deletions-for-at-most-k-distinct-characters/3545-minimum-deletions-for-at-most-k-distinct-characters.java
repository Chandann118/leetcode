class Solution {
    public int minDeletion(String s, int k) {
        int[] ct = new int[26];
        for(int i = 0 ; i <s.length(); i++){
            ct[s.charAt(i) - 'a']++;

        }
        Arrays.sort(ct);
        int sum = 0 ; 
        for(int i = 0 ; i <  26 - k; i++){
            sum +=ct[i];
        }
        return sum;
    }
}