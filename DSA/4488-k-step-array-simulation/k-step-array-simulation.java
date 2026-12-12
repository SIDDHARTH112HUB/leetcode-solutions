class Solution {
    public int[] simulateArray(int[] nums, int k) {
        
        for(int j=0;j<k;j++){
            int[] copy = Arrays.copyOf(nums, nums.length);
        for(int i=0;i<nums.length;i++){
            if(i>0 && nums[i] > nums[i - 1])
            copy[i]++;

            if(i<nums.length-1 && nums[i] <= nums[i + 1])
            copy[i]--;
        }
        nums = copy;
        }
        return nums;

    }
}