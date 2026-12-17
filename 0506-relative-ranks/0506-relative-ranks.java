import java.util.*;
class Solution {
    public String[] findRelativeRanks(int[] score) {
          List<Integer> list=new ArrayList<>();
      
         for(int ele:score)
       list.add(ele);
        Arrays.sort(score);
        int k=0,j=score.length-1;
        while(k<j)
        {
            int t=score[k];
            score[k]=score[j];
            score[j]=t;
            k++;j--;
        }
     
       String arr[]=new String[score.length];
       for(int i=0;i<score.length;i++)
       {
            if(i==0)
                arr[list.indexOf(score[i])]="Gold Medal";
            else if(i==1)
                arr[list.indexOf(score[i])]="Silver Medal";
            else if(i==2)
                arr[list.indexOf(score[i])]="Bronze Medal";
            else
            {
                arr[list.indexOf(score[i])]=String.valueOf(i+1);
            }
       }
       return arr;
    }
}