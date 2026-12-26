class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        int total = n*n;
        int max = maxWeight /w;
        return max<=total? max:total; 
    }
}