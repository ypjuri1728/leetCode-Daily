class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        make(1,n,k,new ArrayList<>(),result);
        return result;
    }
   void  make(int start , int n ,int k, List<Integer> ans,List<List<Integer>> result){
        if(ans.size() == k ){
            result.add(new ArrayList<>(ans));
            return;
        }
        for(int i =start;i<= n;i++){
        //pick
        ans.add(i);
        make(i+1,n,k,ans,result);

        //backtrack
        ans.remove(ans.size()-1);
        }
    }
}