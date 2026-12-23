class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        Map<Character,Integer> mp = new HashMap<>();
        for(int i=0;i<limits.length;i++){
            mp.put(chars.charAt(i),limits[i]);
        }
        int ans=0;
        for(char c:word.toCharArray()){
            if(mp.containsKey(c) && mp.get(c)>0)
            {
                ans+=1;
                mp.merge(c,-1,Integer::sum);
            }
        }
        return ans;
    }
}