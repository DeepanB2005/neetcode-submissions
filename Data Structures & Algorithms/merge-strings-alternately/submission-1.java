class Solution {
    public String mergeAlternately(String w1, String w2) {
        StringBuilder sb=new StringBuilder();
        int l=0;
        int r=0;
        
        while(l<w1.length() && r<w2.length())
        {
            sb.append(w1.charAt(l++));
            sb.append(w2.charAt(r++));
        }

            while(l<w1.length())
            {
                sb.append(w1.charAt(l++));
            }
        

            while(r<w2.length())
            {
                sb.append(w2.charAt(r++));
            }

        return sb.toString();
    }
}