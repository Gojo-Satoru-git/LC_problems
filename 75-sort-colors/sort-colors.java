class Solution {
    private void swap(int[] nums,int a,int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp; 
    }
    public void sortColors(int[] nums) {
        int low = 0 , mid = 0 , high = nums.length - 1;
        for(int i = 0 ; i < nums.length ; ++i){
            if(nums[mid] == 2){
                swap(nums,mid,high);
                --high;
            }else if(nums[mid] == 0){
                swap(nums,mid,low);
                low++;
                ++mid;
                
            }else{
                mid++;
            }
        }
    }
}