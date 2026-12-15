class Solution {
    public int reqdays(int[] weights , int capacity){
        int days = 1;
        int load = 0;
        int n = weights.length;
        for(int i = 0; i <= n-1 ; i++){
            if(load + weights[i] > capacity){
                days = days+1;
                load = weights[i];
            }
            else{
                load += weights[i];
            }
           
        }
        return days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int max = weights[0];
        int sum = 0;

        for(int i = 0; i < weights.length; i++){

           sum += weights[i];

        if(weights[i] > max){
        max = weights[i];
    }
}
    int low = max;
    int high = sum;
    while(low <= high){
        int mid = (low + high)/2;
        int ndays = reqdays(weights , mid);
        if(ndays <= days){
            high = mid-1;
        }
        else{
            low = mid+1;
        }

        

    }
    return low;


}
}