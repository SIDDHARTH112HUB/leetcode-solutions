class Solution {
    public String generateTag(String caption) {
        String ltrim = caption.stripLeading();  // "Hello World   "
String rtrim = ltrim.stripTrailing(); // "   Hello World"
        StringBuilder sb = new StringBuilder("#");
        String [] l = rtrim.split(" ");
        if(l.length==0)
        return "#";
        String s1 = l[0];
        for(char c: s1.toCharArray()){
            if(Character.isAlphabetic(c)){
                sb.append(Character.toLowerCase(c));
            }
        }
        for(int i=1;i<l.length;i++){
            s1 = l[i];
            int j=0;
            for(char c: s1.toCharArray()){
                if(j==0){
                    if(Character.isAlphabetic(c)){
                        sb.append(Character.toUpperCase(c));
                    }
                }
                else if(Character.isAlphabetic(c)){
                    sb.append(Character.toLowerCase(c));
                }
                j++;
            }
        }

        return sb.substring(0, Math.min(sb.length(), 100));
    }
}