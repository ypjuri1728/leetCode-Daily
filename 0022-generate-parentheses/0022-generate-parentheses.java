class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        slove("",0,0,n,ans);
        return ans;
        
    }
    void slove(String s,int open ,int close, int n,List<String> ans){
        if(s.length()== 2*n){
            ans.add(s);
            return;
        }if(open <n){
            slove(s+"(",open+1,close,n,ans);
        }
        if(close <open){
            slove(s+")",open,close+1,n,ans);
        }
    }
}