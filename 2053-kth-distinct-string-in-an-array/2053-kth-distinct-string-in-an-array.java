import java.util.*;
class Solution {
    public String kthDistinct(String[] arr, int k) {
      Map<String,Integer> map=new HashMap<>();
      for(int i=0;i<arr.length;i++)
      {
        String str=arr[i];
        map.put(str,map.getOrDefault(str,0)+1);
      }  
     for(String key : arr)
      {
        int ans=map.get(key);
        if(ans==1)
        {
            k--;
        }
        if(k==0)
        {
            return key;
        }
      }
      return "";
    }
}