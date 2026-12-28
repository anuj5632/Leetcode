class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int r = -1;

        for(int i = 0;i<n;i++){
            if(lights[i] > 0){
                r = Math.max(r,i+lights[i]);
            }
            else if(i <= r){
                lights[i] = -1;
            }
        }

        int left = n;
        int gap = 0;
        int ans = 0;

        for(int i = n-1;i>=0;i--){
            if(lights[i] > 0){
                left = Math.min(left,i-lights[i]);
            }
            if(lights[i] == 0 && i < left){
                gap++;
            }
            else{
                ans += (gap+2)/3;
                gap = 0;
            }
        }

        return ans+(gap+2)/3;
    }
}