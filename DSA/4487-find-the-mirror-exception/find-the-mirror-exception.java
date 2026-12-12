class Solution {
    public int findMirrorException(int[] nums) {
        int [] t = new int [101];
        for(int i:nums){
            t[i]++;
        }
        for(int i:nums){
            int k =i;
            int d=0;
            while(i>0){
                d=d*10+i%10;
                i=i/10;
            }
            if(t[d]==0)
            return k;
        }
        return -1;
    }
}