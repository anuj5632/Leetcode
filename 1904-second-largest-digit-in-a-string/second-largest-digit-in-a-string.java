class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        List<Integer> list = new ArrayList<>();
        for(int i = 0;i<n;i++){
            if(Character.isDigit(s.charAt(i))){
                int num = s.charAt(i) - '0';
                list.add(num);
            }
        }
        int maxI = -1;
        int maxII = -1;
        for(int i = 0;i<list.size();i++){
            int num = list.get(i);
            if(num > maxI){
                maxII = maxI;
                maxI = num;
            }
            else if(num < maxI && num > maxII){
                maxII = num;
            }
        }
        // if(maxI == maxII){
        //     return -1;
        // }
        return maxII;
    }
}