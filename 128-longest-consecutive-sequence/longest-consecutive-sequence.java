class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        if(nums.length==0){ return 0;}
        int maxlen=0;
        for(int n:nums){
            set.add(n);
        }
        for(int n:set){
            if(!set.contains(n-1)){
            int count=1;
            int curr=n;
            
            while(set.contains(curr+1)){
                curr++;
                count++;
            }
            maxlen=Math.max(count,maxlen);
            }
        }
        return maxlen;

    }
}