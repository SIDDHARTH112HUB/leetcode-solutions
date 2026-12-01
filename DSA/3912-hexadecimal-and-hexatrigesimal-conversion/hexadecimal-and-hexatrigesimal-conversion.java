class Solution {
    public String concatHex36(int n) {
        long t = n;
        long h = t*t;
        long ht = t*t*t;
        char[] hexChars = "0123456789ABCDEF".toCharArray();
        StringBuilder hex = new StringBuilder();

        while (h > 0) {
            long remainder = h % 16;
            hex.append(hexChars[(int)remainder]);
            h /= 16;
        }
        char[] hexTGChars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

        StringBuilder hext = new StringBuilder();
        while (ht > 0) {
            long remainder = ht % 36;
            hext.append(hexTGChars[(int)remainder]);
            ht /= 36;
        }
        return hex.reverse().toString()+hext.reverse().toString();
    }
}