class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String pref="";
      for(int i=0;i<words.length;i++)
      {
        pref+=words[i];
        if(pref.equals(s))
        return true;
      }  
      return false;
    }
}