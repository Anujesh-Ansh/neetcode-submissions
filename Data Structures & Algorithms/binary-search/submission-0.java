class Solution {
    public int search(int[] nums, int target) {
        int l = 0;
        int r = nums.length -1;
        while(l<=r){
            int c = (l+r)/2;
            int m = nums[c];
            
            if(m == target){
                return c;
            }
            else if(target > m){
                l = c+1;
            }else{
                r=c-1;
            }
        }
        return -1;
    }
}