class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : arr1){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num : arr2){
            int freq = map.get(num);

            for(int i=0;i<freq;i++){
                ans.add(num);
            }
            map.remove(num);
        }
        ArrayList<Integer> remaining = new ArrayList<>();
        for(int num : map.keySet()){
            int freq = map.get(num);

            for(int i=0;i<freq;i++){
                remaining.add(num);
            }
        }
        Collections.sort(remaining);
        ans.addAll(remaining);

        int[] result = new int[ans.size()];

        for(int i=0;i<ans.size();i++){
            result[i] = ans.get(i);
        }
        return result;
    }
}