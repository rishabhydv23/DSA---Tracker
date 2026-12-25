class Solution {
    public int findLHS(int[] nums) {
        HashMap<Integer,Integer>mp = new HashMap<>();

        for(int num:nums){
            mp.put(num,mp.getOrDefault(num,0)+1);
        }

        int ans=0;
        for(int num : mp.keySet()){
            if(mp.containsKey(num+1)){
                int count = mp.get(num) + mp.get(num+1);
                ans = Math.max(ans,count);
            }
        }
        return ans;
    }

}