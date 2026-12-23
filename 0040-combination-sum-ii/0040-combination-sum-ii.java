class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        make(0,candidates,target,new ArrayList<>(),result);
        return result;
    }
    void make(int index, int[] candidates,int target, List<Integer> ans,List<List<Integer>> result){
        if( target == 0){
            result.add(new ArrayList<>(ans));
            return;
        }
        for(int i =index;i<candidates.length;i++){
            if(candidates[i]>target){
                break;
            }
            if( i >index && candidates[i] == candidates[i-1]){
                continue;
            }
        
        //pick
        ans.add(candidates[i]);
        make(i+1,candidates,target-candidates[i],ans,result);

        //backtrack
        ans.remove(ans.size()-1);
        }
    }
}