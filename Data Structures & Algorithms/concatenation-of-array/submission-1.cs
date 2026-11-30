public class Solution {
    public int[] GetConcatenation(int[] nums) {
        int[] a=new int[nums.Length*2];
        for(int i=0;i<nums.Length;i++)
        {
            a[i]=a[nums.Length+i]=nums[i];
        }
        return a;
    }
}