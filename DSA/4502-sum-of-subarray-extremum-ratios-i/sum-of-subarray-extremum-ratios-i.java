class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans =0;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<=i;j++){
                int min = nums[j];
                int max = nums[j];
                for(int k=j;k<=i;k++){
                    min = Math.min(min,nums[k]);
                    max = Math.max(max,nums[k]);
                }
                ans+= (double)max/min;
            }
        }
        return ans;
    }
}