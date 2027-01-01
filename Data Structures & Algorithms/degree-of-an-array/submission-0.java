class Solution {
    public int findShortestSubArray(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        HashMap<Integer,Integer> first = new HashMap<>();
        HashMap<Integer,Integer> last = new HashMap<>();

        int maxFreq = 0;
        int ans = n;

        for(int i=0;i<n;i++){
            int num = nums[i];
            map.put(num, map.getOrDefault(num,0)+1);

            if(!first.containsKey(num)){
                first.put(num,i);
            }
            last.put(num,i);

            maxFreq = Math.max(maxFreq,map.get(num));
        }
        for(int num : map.keySet()){
            if(map.get(num) == maxFreq){
                int length = last.get(num) - first.get(num) + 1;

                ans = Math.min(ans,length);
            }
        }
        return ans;
    }
}
