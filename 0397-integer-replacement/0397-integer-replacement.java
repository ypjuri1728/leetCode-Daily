class Solution {
    public int integerReplacement(int n) {
        return (int)slove((long)n);
    }
    long slove(long n){
        if(n ==1) return 0;
        //even
        if(n%2 == 0){
            return 1+ slove(n/2);
        }
        //odd 
        long ans = Math.min(slove(n-1),slove(n+1));
        return 1+ans;
    }
}