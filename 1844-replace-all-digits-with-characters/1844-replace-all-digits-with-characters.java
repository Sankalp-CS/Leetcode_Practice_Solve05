class Solution {
    private char shift(char ch,char n){
        int y=n-'0';
        return (char)(ch+y);
    }
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            if(i%2==0){
                sb.append(s.charAt(i));
            }else{
                sb.append(shift(s.charAt(i-1),s.charAt(i)));
            }
        }
        return sb.toString();
    }
}