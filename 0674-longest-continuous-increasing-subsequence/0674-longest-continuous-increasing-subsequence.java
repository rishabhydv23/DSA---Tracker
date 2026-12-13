class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int n=nums.length;
        int count=1;
        int maxCount=1;
        for(int i=1;i<n;i++){
            if(nums[i] > nums[i-1]){
                count++;
                maxCount=Math.max(maxCount,count);
            }else{
                count=1;
            }
        }
        return maxCount;
    }
}