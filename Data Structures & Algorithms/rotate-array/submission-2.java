class Solution {
    public void rotate(int[] nums, int k) {
        reverse(nums,0,nums.length-1);
        int r=k%nums.length;

        reverse(nums,0,r-1);
        reverse(nums,r,nums.length-1);
    }
    public void reverse(int []nums,int left,int right){
        int l=left;
        int r=right;

        while(l<r){
            int temp=nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
            l++;
            r--;
        }
    }
}