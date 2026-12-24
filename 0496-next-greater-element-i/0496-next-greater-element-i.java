class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Stack<Integer> stack = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();
         for(int num:nums2)
         {
            map.put(num,-1);
         }

        for (int i = nums2.length-1;i>=0;i--) {

            while(!stack.isEmpty() && stack.peek()<=nums2[i])
            {
                stack.pop();
            }
            if(!stack.isEmpty() && stack.peek()> nums2[i])
            {
                map.put( nums2[i],stack.peek());
            }
            stack.push(nums2[i]);
        }

        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }

        return ans;
    }
}