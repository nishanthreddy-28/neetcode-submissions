class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>set = new HashSet<>();

        for(int i=0;i<nums.length ; i++){
            if(set.contains(nums[i]))continue;
            set.add(nums[i]);
        }

        int maxlength = 0 ;

        for(int i=0;i<nums.length ;i++){
            int current = nums[i] ;
            
            if(set.contains(current-1))continue ;

            int length = 1 ;

            while(set.contains(current+1)){
                current = current+1 ;
                length++;
            }
            maxlength = Math.max(maxlength,length);
        }

       return maxlength; 
    }
}
