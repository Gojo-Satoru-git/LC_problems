class KthLargest {
    PriorityQueue<Integer> maxHeap ;
    int k ;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        maxHeap = new PriorityQueue<>((a,b)->(Integer.compare(a,b)));
        for(int n:nums){
            maxHeap.add(n);
        }
    }
    
    public int add(int val) {
        maxHeap.add(val);
        while(maxHeap.size() > k)maxHeap.poll();
        return maxHeap.peek();

    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */