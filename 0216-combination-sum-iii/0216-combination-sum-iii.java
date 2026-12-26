class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>();
        make(1,k,n,0,new ArrayList<>(),result);
        return result;
    }
    void make(int index,int k ,int n,int sum, List<Integer> ans, List<List<Integer>> result){
        if(ans.size() == k){
            if(sum == n){
            result.add(new ArrayList<>(ans));
            }
            return;
        }
        for(int i = index;i <= 9;i++){
        //pick
        ans.add(i);
        make(i+1,k,n,sum+i,ans,result);

        //backtrack
        ans.remove(ans.size()-1);
        }
    }
}