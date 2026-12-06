class Solution {
    public int majorityElement(int[] nums) {
        int majority=nums[0];
        int votecount=1;

        for(int i=1;i<nums.length;i++){
            if(majority==nums[i]){
                votecount++;
            }
            else{
                votecount--;
                if(votecount==0){
                    votecount=1;
                    majority=nums[i];
                }
            }
        }
        return majority;
    }
}