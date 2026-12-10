class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq =
    new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<stones.length;i++){
            pq.offer(stones[i]);
        }
        while(pq.size()>1){
            int first=pq.poll();
            int second=pq.poll();
            int diff =Math.abs(first-second);
            if(diff!=0)pq.offer(diff);
        }
        if(pq.size()==0)return 0;
        
  else return pq.poll(); }
}