class Solution {
    public long minCuttingCost(long n, long m, long k) {
        long ans =0;
        while(n>=k){
            n = n-k;
            ans+=n*k;
        }
        while(m>=k){
            m = m-k;
            ans+=m*k;
        }
        return ans;
    }
}