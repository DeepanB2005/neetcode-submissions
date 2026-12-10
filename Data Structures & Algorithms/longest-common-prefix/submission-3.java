class Solution {
    public String longestCommonPrefix(String[] strs) {
        // StringBuilder sb=new StringBuilder();
        String a=strs[0];
        int r=a.length();
        for(int i=1;i<strs.length;i++)
        {
            String t=strs[i];
            
            while(t.indexOf(a.substring(0,r))!=0)
            {
                if(r<=0)return "";
                r--;

            }
        }
        return a.substring(0,r);
    }
}