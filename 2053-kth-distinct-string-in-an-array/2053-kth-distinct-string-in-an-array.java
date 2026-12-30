class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(int i = 0;i<arr.length;i++)
        {
            String word = arr[i];
            map.put(word,map.getOrDefault(word,0)+1);
        }
        ArrayList<String> list = new ArrayList<>();
        for(String word:arr)
        {
            if(map.get(word)==1)
            {
                 k--;
                 if(k == 0)
                 {
                    return word;
                 }
            }

        }
        return "";
         
    }
}