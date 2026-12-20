class Solution {
    public int lengthOfLongestSubstring(String s) {
        
       
    //     int left=0;
        int maxlen=0;

    //    for(int right=0;right<s.length();right++){
    //      while(set.contains(s.charAt(right))){
    //         set.remove(s.charAt(left));
    //         left++;
    //      }

    //      set.add(s.charAt(right));
    //      maxlen=Math.max(maxlen,right-left+1);
    //    }
    //    return maxlen;
   for(int i=0;i<s.length();i++){
     HashSet<Character> set = new HashSet<>();
     for(int j=i;j<s.length();j++){
        char ch = s.charAt(j);
        if(set.contains(ch)) break;

        set.add(ch);
        maxlen=Math.max(maxlen,j-i+1);
     }
   }
   return maxlen;

    }
}
