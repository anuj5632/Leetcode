class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> rem = new ArrayList<>();
        List<Integer> res = new ArrayList<>();
        int n = arr1.length;
        int m = arr2.length;

        for(int i = 0;i<m;i++){
            map.put(arr2[i],0);
        }

        for(int i = 0;i<n;i++){
            if(map.containsKey(arr1[i])){
                map.put(arr1[i],map.get(arr1[i])+1);
            }
            else{
                rem.add(arr1[i]);
            }
        }

        Collections.sort(rem);

        for(int i = 0;i<m;i++){
            for(int j = 0;j<map.get(arr2[i]);j++){
                res.add(arr2[i]);
            }
        }

        res.addAll(rem);

        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}