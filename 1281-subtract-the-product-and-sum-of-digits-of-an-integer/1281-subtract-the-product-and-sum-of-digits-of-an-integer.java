class Solution {
    public int subtractProductAndSum(int n) {
        return check(n,1,0);
    }
    int check(int n, int product, int sum){
        if( n ==0){
            return product - sum;
        }
        int digits = n%10;
        int p = product*digits;
        int s = sum +digits;
        return check(n/10,p, s);
    }
}
