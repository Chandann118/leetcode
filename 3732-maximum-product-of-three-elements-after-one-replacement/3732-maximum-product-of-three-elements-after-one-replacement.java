class Solution {
    public long maxProduct(int[] nums) {
        long  m = 0 , mx= 0;
        for(int x : nums){
            long v=Math.abs((long) x);
            if(v > m){
                mx = m;
                m = v;
            }else if(v > mx){
                mx = v;
            }
        }
        return m * mx *  100000L;
    }
}