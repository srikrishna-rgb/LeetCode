class Solution {
    public int sumbyD(int[] nums , int div){
        int sum = 0 ;
        int n = nums.length;
        for(int i = 0 ; i < n ; i++){
        sum += Math.ceil((double)nums[i] / div);

        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low =0 ;
        int high = 0;
        for (int num : nums) {
        high = Math.max(high, num);
    }
        while(low <= high){
            int mid = (low + high)/2;
            if(sumbyD(nums,mid) <= threshold){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        return low;

    }
    
}