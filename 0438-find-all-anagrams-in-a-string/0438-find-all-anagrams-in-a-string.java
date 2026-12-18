class Solution {
    public List<Integer> findAnagrams(String s, String p) {
         List<Integer> list=new ArrayList<>();
        if(s.length() < p.length())
    return list;
        HashMap<Character,Integer> h=new  HashMap<>();
       
       int freq[]=new int[26];
       int freq1[]=new int[26];
       for(char ch:p.toCharArray())
       {
          freq[ch-'a']++;
       }
       for(int i=0;i<p.length();i++)
       {
        freq1[s.charAt(i)-'a']++;
       }
       for(int i=0;i<=s.length()-p.length();i++)
       {
        if(Arrays.equals(freq,freq1))
        list.add(i);
        if(i+p.length()<s.length()){
        freq1[s.charAt(i)-'a']--;
        freq1[s.charAt(i+p.length())-'a']++;
        }
       }
       return list;
    }
}