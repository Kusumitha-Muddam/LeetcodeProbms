import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(map.size()<=k)
        return 0;
        List<Map.Entry<Character,Integer>> list=new ArrayList<>(map.entrySet());
         Collections.sort(list,(a,b)->{
            int fa=a.getValue();
            int fb=b.getValue();
            if(fa!=fb)
            {
                return fa-fb;
            }else
            return fa-fb;
         });
         int c=0;
        for(int i=0;i<list.size()-k;i++){
            c+=list.get(i).getValue();
           
        }
        return c;
    }
}