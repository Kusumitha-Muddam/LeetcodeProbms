class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
     int []freq=new int[101];
     List<Integer> list=new ArrayList<>();
       for(int ele:bulbs)
       {
            freq[ele]++;
       } 
       for(int i=0;i<101;i++)
       {
         if(freq[i]%2==1)
         list.add(i);
       }
    return list;
    }
}