// o(n) time and o(n) space
// The idea is to traverse the ratings array from left to right and then from right to left.
// In the first pass, we assign candies to each child based on the ratings of their left neighbor. In the second pass, we assign candies based on the ratings of their right neighbor. Finally, we take the maximum of the two values for each child and sum them up to get the total number of candies needed.

class Solution {
    public int candy(int[] r) {
        int []left = new int[r.length];
        int []right = new int[r.length];

        int n = r.length;
        left[0]=1;
        right[n-1] =1;
        for(int i=1;i<n;i++){
            if(r[i]>r[i-1])
            left[i] = left[i-1]+1;
            else
            left[i] = 1;
        }
        for(int i=n-2;i>=0;i--){
            if(r[i]>r[i+1])
            right[i] = right[i+1]+1;
            else
            right[i] = 1;
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=Math.max(left[i],right[i]);
        }
        return sum;
    }
}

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
            if(r[i]>r[i+1]){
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

// Greedy Approach
// Time Complexity = O(n) where n is the length of the ratings array.
// Space Complexity = O(1) as we are using only a constant amount of space.
// The idea is to traverse the ratings array and keep track of the length of the increasing and decreasing sequences. We can calculate the number of candies needed for each sequence and add them up to get the total number of candies needed.
class Solution {
    public int candy(int[] r) {
        if (r.length == 0) return 0;
        int sum =1;
        int i=1;
        int n=r.length;
        while(i<n){
            if(r[i]==r[i-1]){
                sum+=1;
                i++;
                continue;
            }
            int peak =1;
            while(i<n && r[i]>r[i-1]){
                peak++;
                sum+=peak;
                i++;
            }
            int down =1;
            while(i<n && r[i]<r[i-1]){
                sum+=down;
                down++;
                i++;
            }
            if(down>peak){
                sum+=down-peak;
            }
        }
        return sum;
    }
}