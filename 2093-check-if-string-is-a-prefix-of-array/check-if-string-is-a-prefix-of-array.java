class Solution {
    public boolean isPrefixString(String s, String[] words) {
    String temp = "";
    boolean ans = false;
    for ( int i = 0 ; i < words.length ; i++) {
        temp += words[i];
        if ( temp.equals(s) == true) {
            ans = true;
            break;
        }
      }  
      return ans;
    }
}