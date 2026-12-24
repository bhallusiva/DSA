class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int[] ans = new int[temperatures.length];
        for(int i = 0; i<temperatures.length;i++)
        {
            ans[i]=0;
        }   
        Stack<Integer> st = new Stack<>();
        for(int i = temperatures.length-1;i>= 0;i--)
        {
            int days = 1;
            while(!st.isEmpty() && temperatures[st.peek()]<=temperatures[i])
            {
                st.pop();

            }
            if(!st.isEmpty())
            {
                ans[i] = st.peek()-i;
            }
            st.push(i);
        }
        return ans;
    }
}