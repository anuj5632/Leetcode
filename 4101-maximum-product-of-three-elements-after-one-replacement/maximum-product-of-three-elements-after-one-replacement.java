class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long a = 0;
        long b = 0;
        for(int i = 0;i<n;i++){
            int num = Math.abs(nums[i]);
            if(num > a){
                b = a;
                a = num;
            }
            else if(num > b){
                b = num;
            }
        }
        long res = a * b * 100_000;
        return res;
    }
}