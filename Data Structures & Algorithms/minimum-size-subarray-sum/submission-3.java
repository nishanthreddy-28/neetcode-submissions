class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0;
        int maxlength=Integer.MAX_VALUE;
        int sum=0;

        for(int right=0;right<nums.length;right++){
            sum+=nums[right];

            while(sum>=target){
                maxlength=Math.min(maxlength,right-left+1);
                sum-=nums[left];
                left++;
            }
           
        }
        if(maxlength==Integer.MAX_VALUE)return 0;
        return maxlength;
    }
}