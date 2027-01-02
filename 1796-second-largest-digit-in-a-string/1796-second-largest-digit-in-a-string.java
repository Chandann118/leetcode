class Solution {
    public int secondHighest(String s) {
        boolean sn = false;
        for(char ch : "9876543210".toCharArray())
            if(s.indexOf(ch) >= 0){
            if(sn)
            return ch - '0';
             sn = true;
        }
        return -1;


        
    }
}