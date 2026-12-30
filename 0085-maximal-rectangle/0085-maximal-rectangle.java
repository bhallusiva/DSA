class Solution {

    public static int largestRectangleArea(int[] nums) {
        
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

    public int maximalRectangle(char[][] matrix) {
        
        int n = matrix[0].length;
        int m = matrix.length;

        int[][] pSum = new int[m][n];
        for(int i = 0; i<m;i++)
        {
            int sum = 0;
            for(int j = 0;j<n;j++)
            {
                if(matrix[i][j]=='1')
                {
                    int num = matrix[i][j] - '0';
                    if(i==0)
                    {
                        pSum[i][j] = num;
                    }else{
                        pSum[i][j] = pSum[i-1][j]+num;
                    }
                    
                }
                if(matrix[i][j]=='0'){
                    pSum[i][j] = 0;
                }
                 
                
            }
        }
        int maxArea = 0;
        for(int i = 0;i<m;i++)
        {
            maxArea = Math.max(maxArea,largestRectangleArea(pSum[i]));
        }
        return maxArea;
    }
}