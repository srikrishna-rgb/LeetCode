class Solution {
    public int CountofStudents(int[] nums , int pages){
        int student = 1;
        int pagesstudenthas = 0;
        for(int i = 0; i < nums.length ; i++){
            if(pagesstudenthas + nums[i] <= pages){
                pagesstudenthas += nums[i];
            }
            else{
                student++;
                pagesstudenthas = nums[i];
            }
        }
        return student;
    }
    public int splitArray(int[] nums, int k) {
        int max = nums[0];
        int sum = 0;
        for(int i = 0; i<nums.length ; i++){
            sum += nums[i];
        
        if(nums[i] > max){
            max = nums[i];
        }
        }
        int low = max;
        int high = sum;
        while(low <= high){
            int mid = (low+high)/2;
            int numberofstudents = CountofStudents(nums , mid);
            if(numberofstudents > k){
                low = mid + 1;
            } 
            else{
                high = mid -1;
            }  
         }
         return low;
    }
}