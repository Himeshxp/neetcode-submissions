class Solution {
    public int lastStoneWeight(int[] stones) {
        int n = stones.length;
        if(n==1) return stones[0];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int num : stones){
            pq.offer(num);
        }
        while(pq.size() > 1){
        int s1=pq.poll();
        int s2=pq.poll();
        if(s1 > s2){
            pq.offer(s1-s2);
        }
        }
        if(!pq.isEmpty()){
            return pq.peek();
        }
        return 0;
    }
}
