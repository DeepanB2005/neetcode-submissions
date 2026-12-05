class Solution {
    public int removeDuplicates(int[] nums) {
        int l=0;
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i+1]!=nums[i])
            {
                nums[l++]=nums[i];
            }
        }
        nums[l++]=nums[nums.length-1];
        return l;
    }
}