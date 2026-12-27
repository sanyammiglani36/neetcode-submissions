class Solution {
    public int waysToSplitArray(int[] nums) {
        int n = nums.length;
        int count = 0;
        long totalSum = 0;
        long leftSum = 0;

        for(int i=0;i<n;i++){
            totalSum = totalSum + nums[i];
        }

        for(int i=0;i<n-1;i++){
            leftSum = leftSum + nums[i];

            long rightSum = totalSum - leftSum;

            if(leftSum >= rightSum){
                count++;
            }
        }
        return count;
    }
}
