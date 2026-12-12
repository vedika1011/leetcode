class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int n:nums){
            if(Math.abs(n)>max1){
                max2=max1;
                max1=Math.abs(n);
            }
            else if(Math.abs(n)>max2){
                max2=Math.abs(n);
            }
        }
        long ans=((long) max1*max2)*100000L;
        return ans;
    }
}