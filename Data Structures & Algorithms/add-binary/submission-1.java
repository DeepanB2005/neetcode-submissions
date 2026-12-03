class Solution {
    public String addBinary(String a, String b) {
        int c=0;
        StringBuilder sb=new StringBuilder();
        int n=0;
        if(a.length()>b.length())
        {
            n=a.length();
        }
        else
        {
            n=b.length();
        }

        for(int i=0;i<n;i++)
        {
            int va=0;
            int vb=0;
            if(i<a.length())
            {
                va+=a.charAt(a.length()-1-i)-'0';
            }
            if(i<b.length())
            {
                vb+=b.charAt(b.length()-i-1)-'0';
            }
            int t=va+vb+c;
            sb.append(t%2);
            c=t/2;

        }
        if(c==1)sb.append(c);
        return sb.reverse().toString();
    }
}