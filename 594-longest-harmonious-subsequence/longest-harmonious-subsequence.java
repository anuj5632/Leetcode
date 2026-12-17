class Solution {
    public int findLHS(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int i = 0;i<n;i++){
            freq.put(nums[i],freq.getOrDefault(nums[i],0)+1);
        }

        int ans = 0;
        for(int num : freq.keySet()){
            if(freq.containsKey(num+1)){
                ans = Math.max(ans,freq.get(num) + freq.get(num+1));
            }
        }
        return ans;
    }
}