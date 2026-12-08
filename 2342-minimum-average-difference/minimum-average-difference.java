class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] pref = new long[n];
        long[] suff = new long[n];

        pref[0] = nums[0];
        suff[n-1] = nums[n-1];

        for(int i = 1;i<n;i++){
            pref[i] = pref[i-1] + nums[i];
        }

        for(int i = n-2;i >= 0;i--){
            suff[i] = suff[i+1] + nums[i];
        }

        long mindiff = Long.MAX_VALUE;
        int minI = 0;

        for(int i = 0;i<n;i++){
            long a1 = pref[i]/(i+1);
            long a2 = (i == n-1) ? 0 : suff[i+1]/(n-i-1);

            long diff = Math.abs(a1-a2);

            if(diff < mindiff){
                mindiff = diff;
                minI = i;
            }
        }

        return minI;
    }
}