class Solution {
    public int[] productExceptSelf(int[] nums) {
        int pre=1,post=1;
        int n=nums.length;
        
        int[]ans = new int[n];
        ans[0]=1;
        for(int i=1;i<n;i++){
            
            ans[i]=pre*nums[i-1];
            pre=ans[i];
        }
        for(int i=n-1;i>=0;i--){
            
            ans[i] = post * ans[i];
            post = post * nums[i];
        }
        return ans;
    }
}