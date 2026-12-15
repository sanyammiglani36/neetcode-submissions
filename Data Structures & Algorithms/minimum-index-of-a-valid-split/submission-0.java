class Solution {
    public int minimumIndex(List<Integer> nums) {
        int n = nums.size();
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int dominant = -1;
        int count = 0;

        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            if(entry.getValue() > n/2){
                dominant = entry.getKey();
                count = entry.getValue();
                break;
            }
        }
        int leftCount = 0;
        for(int i=0;i<n-1;i++){
            if(nums.get(i) == dominant){
                leftCount++;
            }
            int rightCount = count - leftCount;
            int leftLength = i+1;
            int rightLength = n - leftLength;

            if(leftCount > leftLength/2 && rightCount > rightLength/2){
                return i;
            }
        }
        return -1;
    }
}