class Solution {
    public boolean search(int[] nums, int target) {
        // for(int i=0; i< nums.length;i++){
        //     if(nums[i] == target){
        //         return true;
        //     }
        // }
        // return false;

        int low = 0;
        int high = nums.length - 1;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(nums[mid] == target){
                return true;
            }
            else if(nums[low] == nums[mid] && nums[high] == nums[mid]){
                low++;high--;
                continue;
            }
            else if(nums[low] <= nums[mid]){
                if(target < nums[mid] && nums[low] <= target){
                    high = mid - 1;
                }else{
                    low = mid + 1;
                }
            }
            else{
                if(target > nums[mid] && target <= nums[high]){
                    low = mid + 1;
                }else{
                    high = mid - 1;
                }
            }
        }
        return false;
    }
}