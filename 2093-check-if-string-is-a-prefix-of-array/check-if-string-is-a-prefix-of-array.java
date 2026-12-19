class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String t="";
        for(String w:words){
            t +=w;
            if(t.equals(s)) return true;
            if(t.length()>s.length()) return false;
        }
        return false;
    }
}