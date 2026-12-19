class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String a="";
        for(String s1:words){
            a+=s1;
            if(a.equals(s)){
                return true;
            }
            if(a.length()>s.length()){
                return false;
            }
        }
        
        return false;
    }
}