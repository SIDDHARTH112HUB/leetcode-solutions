// Brute Force Approach
// Time Complexity = O(3^n) where n is the length of the string s. In the worst case, we can have 3 choices for each character in the string (i.e., '(', ')' or '*').

class Solution {
    public boolean checkValidString(String s) {
        return isValid(s,0,0);
    }
    boolean isValid(String s, int i, int cnt){
        if(cnt<0)
        return false;
        if(i== s.length() && cnt!=0){
            return false;
        }
        if(i==s.length() && cnt==0){
            return true;
        }

        if(s.charAt(i)=='('){
            return isValid(s,i+1,cnt+1);
        }

        else if(s.charAt(i)==')'){
            return isValid(s,i+1,cnt-1);
        }
        else{
            return isValid(s,i+1,cnt) || isValid(s,i+1,cnt-1) || isValid(s,i+1,cnt+1);
        }
    }
}

// Optimized Approach
// Time Complexity = O(n^2) where n is the length of the string s.
// Space Complexity = O(n^2) for the dp array.
// here we use memoization to store the results of subproblems in a 2D array dp, where dp[i][cnt] represents whether the substring s[i:] can be valid with cnt open parentheses.

class Solution {
    int [][]dp ;
    public boolean checkValidString(String s) {
        dp =  new int [101][101];
        return isValid(s,0,0);
    }
    boolean isValid(String s, int i, int cnt){
        if(cnt<0)
        {
            return false;
        }
        if(dp[i][cnt]!=0){
            return dp[i][cnt]==1;
        }
        if(i== s.length() && cnt!=0){
            dp[i][cnt] =2;
            return false;
        }
        if(i==s.length() && cnt==0){
            dp[i][cnt] =2;
            return true;
        }
        boolean t = false;
        if(s.charAt(i)=='('){
            t= isValid(s,i+1,cnt+1);
        }
        else if(s.charAt(i)==')'){
            t= isValid(s,i+1,cnt-1);
        }
        else{
            t= isValid(s,i+1,cnt) || isValid(s,i+1,cnt-1) || isValid(s,i+1,cnt+1);
        } 
        if(t==false){
            dp[i][cnt] = 2;
        }
        else{
            dp[i][cnt] = 1;
        }
        return t;
    }
}

// Greedy Approach
// Time Complexity = O(n) where n is the length of the string s.
// Space Complexity = O(1) as we are using only a constant amount of space.
// most optimal approach is to keep track of the minimum and maximum number of open parentheses that can be formed at each step. If at any point the maximum number of open parentheses becomes negative, we return false. If at the end the minimum number of open parentheses is zero, we return true.
class Solution {
    public boolean checkValidString(String s) {
        int min=0,max=0;
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c=='('){
                min ++;
                max ++;
            }
            else if(c==')'){
                min--;
                max--;
            }
            else{
                min-=1;
                max++;
            }
            if(max<0)
            return false;
            if(min<0)
            min=0;
        }
        return min==0;
    }
}
