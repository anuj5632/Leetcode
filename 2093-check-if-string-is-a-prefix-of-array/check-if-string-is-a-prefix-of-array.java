class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int m = words.length;
        int i = 0;
        int j = 0;
        while(i < n && j < m){
            for(int k = 0;k<words[j].length();k++){
                if(i >= n || words[j].charAt(k) != s.charAt(i)){
                    return false;
                }
                i++;
            }
            j++;
        }
        return i == n;
    }
}