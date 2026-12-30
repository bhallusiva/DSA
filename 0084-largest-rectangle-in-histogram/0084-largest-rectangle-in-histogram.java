class Solution {
    public int largestRectangleArea(int[] nums) {
        
        int n =nums.length;
        int[] pse = new int[n];
        int[] nse = new int[n];

        Stack<Integer> st = new Stack<>();
        for(int i = 0;i<nums.length;i++)
        {
            while(!st.isEmpty() && nums[st.peek()]>=nums[i])
            {
                st.pop();
            }
            pse[i] = st.isEmpty() ? -1:st.peek();
            st.push(i);
        }
        st.clear();
         for(int i = nums.length-1;i>=0;i--)
        {
            while(!st.isEmpty() && nums[st.peek()]>=nums[i])
            {
                st.pop();
            }
            nse[i] = st.isEmpty() ?nums.length:st.peek();
            st.push(i);
        }
        int maximum = 0;
        for(int i = 0;i<nums.length;i++)
        {
            maximum = Math.max(maximum,nums[i]*(nse[i]-pse[i]-1));
        }
        return maximum;

    }
}