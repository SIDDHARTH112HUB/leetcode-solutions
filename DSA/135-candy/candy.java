class Solution {
    public int candy(int[] r) {
        int []left = new int[r.length];

        int n = r.length;
        left[0]=1;
        for(int i=1;i<n;i++){
            if(r[i]>r[i-1])
            left[i] = left[i-1]+1;
            else
            left[i] = 1;
        }
        int sum=Math.max(1,left[n-1]), right=1,cur =0;
        for(int i=n-2;i>=0;i--){
            if(r[i]>r[i+1])
            {
                cur = right+1;
                
            }
            else
            cur = 1;
            right =cur;

            sum+=Math.max(cur,left[i]);
        }
        
        return sum;
    }
}