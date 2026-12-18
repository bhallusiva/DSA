class Solution {

    boolean possible(int mid , int[] nums,int k)
    {
        long windowsize = 0;
        long totalsize = 0;
       for(int i = 0;i<mid;i++)
       {
            windowsize = windowsize+nums[i];
             
       } 
       totalsize = (long)mid*nums[mid-1];
       if(totalsize-windowsize<=k)
       {
            return true;
       }
       int j = 0;
       for(int i = mid ; i < nums.length;i++)
       {
            windowsize = windowsize - nums[j];
            windowsize = windowsize + nums[i];
            totalsize = (long)mid * nums[i];
            j++;
            if(totalsize-windowsize <= k)
            {
                return true;
            }
           
       }
       return false;
    }
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        int low = 1;
        int high = nums.length;
        int ans = 1;
        while(low<=high)
        {
            int mid = low+(high-low)/2;
            if(possible(mid,nums,k))
            {
                ans = mid;
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return ans;
    }
}