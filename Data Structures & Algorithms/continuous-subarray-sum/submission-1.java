class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int n = nums.length;
        HashMap<Long,Integer> map = new HashMap<>();

        map.put(0L,-1);
        long sum = 0;

        for(int i=0;i<n;i++){
            sum = sum + nums[i];
            long remainder = (k == 0) ? sum : sum % Math.abs((long)k);

            if(map.containsKey(remainder)){
                if(i - map.get(remainder) >= 2){
                    return true;
                }
            }
            else{
                map.put(remainder,i);
            }
        }
        return false;
    }
}