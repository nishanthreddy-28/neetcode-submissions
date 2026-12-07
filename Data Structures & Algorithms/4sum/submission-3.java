class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);

        List<List<Integer>>list=new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            if(i>0 && nums[i] == nums[i-1])continue;

            for(int j=i+1;j<nums.length;j++){

             if(j>i+1 && nums[j]==nums[j-1])continue;

            int left=j+1;
            int right=nums.length-1;

            long t=(long)target-(nums[i]+nums[j]);

            while(left<right){
                long sum=(long)nums[left]+nums[right];

                if(sum==t){
                   List<Integer>l=new ArrayList<>();
                   l.add(nums[i]);
                   l.add(nums[j]);
                   l.add(nums[left]);
                   l.add(nums[right]);

                   list.add(l);

                   while(left<right && nums[left]==nums[left+1])left++;
                   while(left<right && nums[right]==nums[right-1])right--;

                   left++;
                   right--;
                }

                else if (sum >t){
                  right--;
                }
                else{
                    left++;
                }
            }
         }
        }
        return list;
    }
}
