class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq=new int[101];
        List<Integer> ans=new ArrayList<>();
        for(int b:bulbs){
            freq[b]++;
        }
        for(int i=0;i<101;i++){
        if(freq[i]%2!=0){
            ans.add(i);
        }
        }
        return ans;

    }
}