class Solution {
    public double fractionalKnapsack(int[] val, int[] w, double wt) {
        // code here
        double ans =0;
        double [][]arr = new double [val.length][2];
        for(int i=0;i<arr.length;i++){
            arr[i][0] = val[i];
            arr[i][1] = w[i];
        }
        Arrays.sort(arr, (a, b) -> Double.compare(b[0]/b[1], a[0]/a[1]));
        for(int i=0;i<arr.length && wt>0;i++){
            if(wt>0){
                if(wt>=arr[i][1]){
                    ans+=arr[i][0];
                    wt-=arr[i][1];
                }
                else{
                    double a = (wt*arr[i][0])/arr[i][1];
                    ans+=a;
                    wt=0;
                }
            }
        }
        return ans;
    }
}