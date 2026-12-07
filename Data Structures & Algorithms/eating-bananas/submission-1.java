class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=0;
        for(int i=0;i<piles.length;i++){
            max=Math.max(max,piles[i]);
        }

        int low=1;
        int high=max;

        while(low<=high){
            int mid=low+(high-low)/2;

            if(canEat(piles,mid,h)){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }

        return low;

    }

    public boolean canEat(int []piles , int value , int h){
        long count=0;

        for(int i=0;i<piles.length;i++){
            if(piles[i]<value){
                count++;
            }
            else{
                if(piles[i]%value ==0){
                    count+=piles[i]/value ;
                }
                else{
                   count+=piles[i]/value + 1 ; 
                }
            }
        }

        return h>=count ;
    }
}
