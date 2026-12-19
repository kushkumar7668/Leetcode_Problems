class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int p1 =0 ;
        for(String a: words ){
            if(p1 >= s.length()) break;
            for(int i = 0; i < a.length(); i++){
                if(p1 == s.length() && i < a.length()) return false;
                if(p1 < s.length() &&  a.charAt(i) != s.charAt(p1)) return false;
                p1++;
            }
        }
        return p1 >= s.length();
    }
}