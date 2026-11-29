class Solution {
    public String reverseVowels(String s) {
        int start=0;
        int end=s.length()-1;
        char[] arr=s.toCharArray();
        String vowels="aeiouAEIOU";
        while(start<end){
            char first=arr[start];
            char last=arr[end];
            if(vowels.indexOf(arr[start])==-1){
                start++;
            }
            else if(vowels.indexOf(arr[end])==-1){
                end--;
            }
            else{
                char temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }
        }
        return new String(arr);
    }
}