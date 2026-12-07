class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr=hamsters.toCharArray();
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='H'){
                if(i>0 && arr[i-1]=='*' ){
                    continue; //check left already fed
                }
                if(i<arr.length-1 && arr[i+1]=='.'){
                    arr[i+1]='*';
                    count++; //check right
                    continue;
                }
                if(i>0 && arr[i-1]=='.'){
                    arr[i-1]='*';
                    count++;
                    continue;
                }
                return -1;
            }
        }
        return count;
    }
}