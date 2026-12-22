class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        for(char c : s.toCharArray()){
            freq[c - 'a']++;
        }

        ArrayList<Integer> f = new ArrayList<>();
        for(int i : freq){
            if(i > 0){
                f.add(i);
            }
        }

        Collections.sort(f);

        int remove = Math.max(0,f.size() - k);
        int ans = 0;
        for(int i = 0;i<remove;i++){
            ans += f.get(i);
        }

        return ans;
    }
}