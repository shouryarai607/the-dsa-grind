class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

        if(bloomDay.length < ((long)m * k)){
            return -1;
            }

        int low = Integer.MAX_VALUE;;
        int high = 0;

        for(int i=0;i<bloomDay.length;i++){
            low = Math.min(low, bloomDay[i]);
            high = Math.max(high, bloomDay[i]);
        }
        int ans = high;

        while(low <= high){
            int mid = low + (high - low) / 2;

            int count = 0;
            int bouquetCount = 0;

            for(int i=0;i<bloomDay.length;i++){
                if(bloomDay[i] <= mid){
                    count++;
                }else{
                    count = 0;
                }
                if(count == k){
                    bouquetCount++;
                    count = 0;
                }
            }

            if(bouquetCount >= m){
                ans = mid;
                high = mid -1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }
}