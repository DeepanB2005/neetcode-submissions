class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb=new StringBuilder();
        String a=strs[0];
        int r=a.length();
        for(int i=1;i<strs.length;i++)
        {
            String s=strs[i];
            if(r>s.length())
            {
                r--;
            }
        
                while(s.indexOf(a.substring(0,r))!=0)
                {
                    r--;
                }
            
        }
        return a.substring(0,r);
    }
}