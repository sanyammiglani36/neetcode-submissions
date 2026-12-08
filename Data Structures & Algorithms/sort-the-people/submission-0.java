class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = heights.length;
        HashMap<Integer,String> map = new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(heights[i],names[i]);
        }
        Integer[] ans = new Integer[n];
        for(int i=0;i<n;i++){
            ans[i] = heights[i];
        }
        Arrays.sort(ans,Collections.reverseOrder());

        String[] result = new String[n];
        for(int i=0;i<n;i++){
            result[i] = map.get(ans[i]);
        }
        return result;
    }
}