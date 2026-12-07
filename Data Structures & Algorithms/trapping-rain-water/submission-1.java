class Solution {
    public int trap(int[] height) {
        int []left=new int[height.length];
        int []right=new int[height.length];

        int maxheight=0;

        for(int i=0;i<height.length;i++){
            maxheight=Math.max(maxheight,height[i]);
            left[i]=maxheight;
        }

        maxheight=0;

        for(int i=height.length-1 ; i>=0 ;i--){
            maxheight=Math.max(maxheight,height[i]);
            right[i]=maxheight;
        }

        int water=0;

        for(int i=0;i<height.length;i++){
            water+=Math.min(left[i],right[i])-height[i];
        }

        return water;
    }
}
