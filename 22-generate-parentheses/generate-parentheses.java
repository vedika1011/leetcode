class Solution {
    public List<String> generateParenthesis(int n) {
        if(n==0){return null;}
        List<String> ans=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        backtrack(n,0,0,sb,ans);
        return ans;

    }
    public void backtrack(int n,int open,int close,StringBuilder sb, List<String> ans){
        if(sb.length()==2*n){ //as there are n pairs of parantheses, every combo must have n ( and n ). hence length of a string would be n+n=2n
            ans.add(sb.toString());
            return;
        }
        if(open<n){
            sb.append('(');
            backtrack(n,open+1,close,sb,ans);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(')');
            backtrack(n,open,close+1,sb,ans);
            sb.deleteCharAt(sb.length()-1); 
        }
    }
}