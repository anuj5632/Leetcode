class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
       // Arrays.sort(nums);
        for(int i = 0;i<n;i++){
            int min =  nums[i];
            int max = nums[i];
            for(int j = i;j<n;j++){
                max = Math.max(max,nums[j]);
                min = Math.min(min,nums[j]);
                sum += max - min;
            }
        }
        return sum;
    }
}