class Solution {
    public int splitArray(int[] nums, int k) {
        int low = Integer.MIN_VALUE;
        long high = 0;

        for(int i=0;i<nums.length;i++){
            low = Math.max(low, nums[i]);
            high += nums[i];
        }

        long ans = high;

        while(low <= high){
            long mid = low + (high - low) / 2;

            long sum = 0;
            int count = 1;

            for(int i=0;i<nums.length;i++){
                if(sum + nums[i] > mid){
                    count++;
                    sum = nums[i];
                }else{
                    sum += nums[i];
                }
            }

            if(count <= k){
                ans = mid;
                high = mid - 1;
            }else{
                low = (int)mid + 1;
            }
        }
        return (int)ans;
    }
}