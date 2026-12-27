class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer,Integer> freq = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int n : hand){
            if(!freq.containsKey(n)){
                pq.offer(n);
            }
            freq.put(n,freq.getOrDefault(n,0)+1);
        }
        while(!pq.isEmpty()){
            int start = pq.poll();
            boolean putBack = true;
            freq.put(start,freq.get(start)-1);
            if(freq.get(start) == 0){
                freq.remove(start);
                putBack = false;
            }
            int size = groupSize - 1;
            int num = start;
            while(size-- > 0){ 
                num++;
                if(!freq.containsKey(num))return false;
                freq.put(num,freq.get(num)-1);
                if(freq.get(num) == 0){
                    freq.remove(num);
                    pq.remove(num);
                }
            }
            if(putBack){
                pq.add(start);
            }
        }
        return true;


    }
}