class Solution {
    public int maxProductDifference(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int first=0,last=0;
        for(int i=0 ; i<n ; i++){
            first = nums[0]*nums[1];
            last = nums[n-1]*nums[n-2];
            
        }
        return last-first;
    }
}