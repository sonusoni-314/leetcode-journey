class Solution {
    public int[] getConcatenation(int[] nums) {
        
        int n = nums.length;
        int[] ans = new int[2*n];
        
        int i = 0, k = 0;

        while(i < n){
            ans[k++] = nums[i++];
        }

        i = 0;
        while(i < n){
            ans[k++] = nums[i++];
        }
        return ans;
    }
}