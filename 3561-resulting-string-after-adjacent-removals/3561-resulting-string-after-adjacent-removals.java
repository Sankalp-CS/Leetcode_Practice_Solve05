class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        Deque<Character> st=new ArrayDeque<>();
        st.push(s.charAt(0));
        int n=s.length();
        for(int i=1;i<n;i++){
            char curr=s.charAt(i);
            if(!st.isEmpty() &&
                (Math.abs(st.peek() - curr) == 1 ||
                 Math.abs(st.peek() - curr) == 25))
                {
                    st.pop();
                }else{
                    st.push(s.charAt(i));
                }
        }
        while(!st.isEmpty()){
            sb.append(st.pollLast());
        }
        return sb.toString();
    }
}