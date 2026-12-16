class Solution {
    public int minimumDeletions(int[] nums) {
        int minidx = 0;
        int maxidx = 0;
        for(int i=1 ; i<nums.length ; i++){
            if(nums[i] < nums[minidx]){
                minidx = i;
            }
            if(nums[i] > nums[maxidx]){
                maxidx = i;
            }
        }
        int left = Math.min(minidx , maxidx);
        int right = Math.max(minidx , maxidx);
        int x1 = right + 1;  
        int x2 = nums.length - left;
        int x3 = (left + 1) + (nums.length - right);
        return Math.min(x1, Math.min(x2, x3)); 
    }
}