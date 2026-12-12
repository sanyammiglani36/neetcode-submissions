class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
        }
        int maxLength = 0;
        for(int num : set){
            if(!set.contains(num-1)){
                int current = num;
                int length = 1;

                while(set.contains(current+1)){
                    current++;
                    length++;
                }
                maxLength = Math.max(length,maxLength);
            }
        }
        return maxLength;
    }
}
