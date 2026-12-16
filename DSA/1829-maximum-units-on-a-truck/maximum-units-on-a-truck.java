class Solution {
    public int maximumUnits(int[][] arr, int wt) {
        int ans=0;
        Arrays.sort(arr, (a, b) -> Integer.compare(b[1], a[1]));
        for(int i=0;i<arr.length && wt>0;i++){
            if(wt>0){
                if(wt>=arr[i][0]){
                    ans+=arr[i][0]*arr[i][1];
                    wt-=arr[i][0];
                }
                else{
                    ans+=wt*arr[i][1];;
                    wt=0;
                }
            }
            
        }
        return ans;
    }
}