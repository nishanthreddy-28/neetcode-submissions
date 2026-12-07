class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int max=0;
        int sum=0;
        for(int i=0;i<weights.length;i++){
            max=Math.max(weights[i],max);
            sum+=weights[i];
        }

        int low=max;
        int high=sum;

        while(low<=high){
            int mid=low+(high-low)/2;

            if(canShip(weights,mid,days)){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
    }

    public boolean canShip(int[] weights, int mid ,int days){
        long count=0;
        int sum=0;

        for(int i=0;i<weights.length;i++){
            sum+=weights[i];

            if(sum>mid){
                count++;
                sum=0;
                sum+=weights[i];
            }
            
        }

        if(sum!=0)count++;

        return days >=count ;
    }
}