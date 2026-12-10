class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);

        int low = 0;
        int high = nums[nums.length - 1] - nums[0];

        int ans = high;

        while(low <= high){
            int mid = low + (high - low) / 2;

            int count =0;
            int left = 0;

            for(int right =0;right<nums.length;right++){

                while(nums[right] - nums[left] > mid){
                    left++;
                }
                count += right - left;
            }

            if(count >= k){
                ans = mid;
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
}