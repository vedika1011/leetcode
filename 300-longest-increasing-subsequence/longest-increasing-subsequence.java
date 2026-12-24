class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int maxLen=1;
        int[] dp=new int[n];
        for(int i=0;i<n;i++){
            dp[i]=1;
        }
        for(int j=1;j<n;j++){
            for(int k=0;k<j;k++){
                if(nums[k]<nums[j]){
                    dp[j]=Math.max(dp[j],dp[k]+1);
                }
            }
            maxLen=Math.max(maxLen,dp[j]);
        }
        return maxLen;
    }

}