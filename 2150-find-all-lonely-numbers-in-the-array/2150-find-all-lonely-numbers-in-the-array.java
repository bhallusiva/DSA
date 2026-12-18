class Solution {
    public List<Integer> findLonely(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num:nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int i = 0; i<nums.length;i++)
        {
            if(nums.length == 1)
            {
                 list.add(nums[i]);
                return list;
            }
           else if(i==0)
            {
                 
                 
                if(map.get(nums[i])<2 && nums[i+1] != nums[i]+1)
                {
                    list.add(nums[i]);
                }
            }else if(i == nums.length-1)
            {
                if(map.get(nums[i])<2 && nums[i-1] != nums[i]-1)
                {
                    list.add(nums[i]);
                }
            }else if(map.get(nums[i])<2 && nums[i+1] != nums[i]+1 && nums[i-1]!=nums[i]-1)
            {
                list.add(nums[i]);
            }
        }
        return list;

    }
}