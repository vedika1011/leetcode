class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int index=0;
        for(int i=0;i<words.length;i++){
            String word=words[i];
            for(int j=0;j<word.length();j++){
                if(index>=s.length()){return false;}
                if(word.charAt(j)!=s.charAt(index)){
                    return false;
                }
                index++;
            }
            if(index==s.length()){return true;}
        }
        
        return false;
    }
}