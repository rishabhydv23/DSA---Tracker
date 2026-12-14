class Solution {
    public int findMaxLength(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i] ==0){
                nums[i] = -1;
            }
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            // Case 1: Subarray starts from index 0
            if (sum == 0) {
                maxLen = i + 1;
            }

            // Case 2: Same prefix sum already exists
            if (map.containsKey(sum)) {
                int len = i - map.get(sum);
                maxLen = Math.max(maxLen, len);
            } else {
                // Store first occurrence only
                map.put(sum, i);
            }
        }

        return maxLen;

    }
}