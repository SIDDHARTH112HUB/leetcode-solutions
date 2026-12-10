class Solution {
    public int maxFreqSum(String s) {
        int []c = new int[26];
        for(char ch:s.toCharArray()){
            c[ch-'a']++;
        } 
        int co=0,v=0;
        for(int i=0;i<26;i++){
            if(i==0 || i==4 || i==8 || i==14 || i==20){
                v= Math.max(c[i],v);
            }
            else{
                co = Math.max(co,c[i]);
            }
        }
        return v+co;
    }
}