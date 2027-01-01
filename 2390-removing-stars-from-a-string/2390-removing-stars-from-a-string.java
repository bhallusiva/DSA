class Solution {
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0;i<s.length();i++)
        {
            if(!st.isEmpty()&&s.charAt(i)=='*')
            {
                st.pop();
                continue;
            }
            st.push(s.charAt(i));
        }
        StringBuffer sb = new StringBuffer();
        while(!st.isEmpty())
        {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}