class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> index = new HashMap<>();
        for(int i  = 0 ; i < nums.length ; ++i){
            index.put(nums[i],i);
        }
        for(int[] op:operations){
            int idx = index.get(op[0]);
            nums[idx] = op[1];

            index.remove(op[0]);
            index.put(op[1],idx);
        }
        return nums;
    }
}