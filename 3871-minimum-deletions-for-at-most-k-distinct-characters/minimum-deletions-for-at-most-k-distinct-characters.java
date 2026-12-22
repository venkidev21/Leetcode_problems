class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> mp=new HashMap<>();

        for(char c: s.toCharArray()){
            mp.put(c,mp.getOrDefault(c,0)+1);
        }

        PriorityQueue<Map.Entry<Character,Integer>> pq=new PriorityQueue<>(
            (a, b) -> a.getValue() - b.getValue()
        );
        pq.addAll(mp.entrySet());

        int rs=0;
        while(pq.size()>k){
            rs+=pq.poll().getValue();
        }
        return rs;
    }
}