class Solution {
    public int missingMultiple(int[] nums, int k) {
     List<Integer> list=new ArrayList<>();
     for(int ele:nums)
     {
        list.add(ele);
     }  
     int i=k; 
     int j=1;
     while(list.contains(i))
     {
        i=k*j++;
     }
return i;
    }
}