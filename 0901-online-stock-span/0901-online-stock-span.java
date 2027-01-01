class StockSpanner {


    Stack<int[]> st = new Stack<>();
    int index = -1;
    public StockSpanner() {
        index = -1;
        st.clear();
    }
    
    public int next(int price) {
        index = index + 1;
       while(!st.isEmpty() && st.peek()[0] <= price )
       {
        st.pop();
       } 
       int ans = st.isEmpty()? index+1 : index-st.peek()[1];
       st.push(new int[]{price,index});
       return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */