class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        for(int i = 0;i<num.length();i++)
        {
            int curr = num.charAt(i)-'0';
            while(!st.isEmpty() && k>0 && (st.peek()-'0'>curr))
            {
                st.pop();
                k= k-1;
            }
            st.push(num.charAt(i));
        }
        while(!st.isEmpty()&&k>0)
        {
            st.pop();
            k = k-1;
        }
        if(st.isEmpty())
        {
            return "0";
        }
          StringBuilder res = new StringBuilder();

        while(!st.isEmpty()) {
            res.append(st.pop());
        }

        res.reverse();

          int start = 0;

        while(start < res.length() && res.charAt(start) == '0') {
            start++;
        }

        if(start == res.length()) {
            return "0";
        }

        return res.substring(start).toString();
    }
}