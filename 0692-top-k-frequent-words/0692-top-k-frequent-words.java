class Solution {
    public List<String> topKFrequent(String[] words, int k) {

        HashMap<String,Integer> map = new HashMap<>();
        for(String word:words)
        {
            map.put(word,map.getOrDefault(word,0)+1);
        }
        PriorityQueue<String> q  = new PriorityQueue<>(
            (a,b)->{if(!map.get(a).equals(map.get(b)))
                {
                    return map.get(a)-map.get(b);
                }
                return b.compareTo(a);
            }
        );
        for(String word : map.keySet())
        {
            q.offer(word);
            if(q.size()>k)
            {
                q.poll();
            }
        }
        ArrayList<String> list = new ArrayList<>();
        for(int i = 0;i<k;i++)
        {
            list.add(q.poll());
        }
     Collections.reverse(list);
     return list;
        


    }
}