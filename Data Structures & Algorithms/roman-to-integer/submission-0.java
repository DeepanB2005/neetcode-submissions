class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int m=0;
        for(int i=0;i<s.length()-1;i++)
        {
            char c=s.charAt(i);;
            if(map.get(c)<map.get(s.charAt(i+1)))
            {
                m-=map.get(c);
            }
            else
            {
                m+=map.get(c);
            }
        }

        return m+map.get(s.charAt(s.length()-1));
    }
}