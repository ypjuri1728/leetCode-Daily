class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        make(0,candidates,0,target,new ArrayList<>(),result);
        return result;
    }
 void make (int index ,int[] candidates,int sum,int target, List<Integer> ans, List<List<Integer>> result){
   
     if(sum == target){
                result.add(new ArrayList<>(ans));
                return;
            }
        if(index == candidates.length || sum >target){
                return;
        }
          

        //pick
        ans.add(candidates[index]);
        sum += candidates[index];
        make(index,candidates,sum,target,ans, result);

        //backtrack
        sum -= candidates[index];
        ans.remove(ans.size()-1);

        //nonpick
        make(index+1,candidates, sum,target,ans,result);

    }
}