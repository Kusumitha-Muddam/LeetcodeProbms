class Solution {
    public long subArrayRanges(int[] nums) {
      long s=0;
        for(int i=0;i<nums.length;i++)
        {
            //s+=nums[i];
              int max=nums[i],min=nums[i];
            for(int j=i;j<nums.length;j++)
            {
          
           min=Math.min(min,nums[j]);
           max=Math.max(max,nums[j]);
           s+=max-min;
            }
        }
        return s;
    }
}