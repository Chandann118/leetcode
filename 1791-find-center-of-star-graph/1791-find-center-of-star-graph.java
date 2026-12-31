class Solution {
    public int findCenter(int[][] edg) {
        int[] first = edg[0];
        int[] sec = edg[1];
        return (first[0] ==sec[0] || first[0] == sec[1]) ? first[0] : first[1];      
    }
}