class Solution {
    public void rotate(int[] nums, int k) {
        // int n=nums.length;
        // int[] temp=new int[n];

        // for(int i=0;i<n;i++){
        //     temp[(i+k)%n]=nums[i];
        // }
        // for(int i=0;i<n;i++){
        //     nums[i]=temp[i];
        // }

        //reversal
        int n=nums.length;
        k=k%n;
        reversal(nums,0,n-1); //reverse full array
        reversal(nums,0,k-1); //reverse first k elements
        reversal(nums,k,n-1); //reverse remaining elements
    }
    public void reversal(int[] nums,int start,int end){
        while(start<end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
    }
}