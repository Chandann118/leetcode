class Solution {
    public int fib(int n) {
        if(n <= 1){
            return n;
        }
        int   p  = 1 , p1 = 0;
        for( int  i = 2; i <=n ; i++){
            int c = p + p1;
            p1 = p;
            p =c;
        }
        return  p;
    }
}