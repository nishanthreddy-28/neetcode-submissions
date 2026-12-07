class Solution {
    public boolean validPalindrome(String s) {
        int left=0;
        int right=s.length()-1;

        while(left<=right){
            if(s.charAt(left)==s.charAt(right)){
                left++;
                right--;
            }
            else{
                return pal(s,left+1,right) || pal(s,left,right-1);
            }
        }
        return true;
    }

    public boolean pal(String s , int left ,int right){
         int l=left;
         int r=right;

         while(l<=r){
            if(s.charAt(l)==s.charAt(r)){
                l++;
                r--;
            }
            else{
                return false;
            }
         }
         return true;
    }
}