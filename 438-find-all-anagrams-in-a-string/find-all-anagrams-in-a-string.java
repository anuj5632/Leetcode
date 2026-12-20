class Solution {
    public boolean isAnagram(String s,int left,int right,String p){
        char[] a = new char[right-left+1];
        char[] b = p.toCharArray();
        for(int i = left;i<=right;i++){
            a[i-left] = s.charAt(i);
        }

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a,b);
    }
    public List<Integer> findAnagrams(String s, String p) {
        int n = s.length();
        int m = p.length();
        ArrayList<Integer> list = new ArrayList<>();
        int left = 0;
        int right = m-1;
        while(right < n){
            if(isAnagram(s,left,right,p)){
                list.add(left);
            }
            left++;
            right++;
        }
        return list;
    }
}