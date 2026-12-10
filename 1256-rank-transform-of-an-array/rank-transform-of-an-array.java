class Solution {
    public int[] arrayRankTransform(int[] arr) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->(Integer.compare(a,b)));
        Map<Integer,Integer> mp  = new HashMap<>();
        for(int n:arr){
            pq.add(n);
        }
        int rank = 0;
        while(!pq.isEmpty()){
            int e = pq.poll();
            if(!mp.containsKey(e))++rank;
            mp.putIfAbsent(e,rank);
        }
        int[] res = new int[arr.length];
        for(int i = 0 ; i < arr.length ; ++i){
            res[i] = mp.get(arr[i]);
        }
        return res;

    }
}