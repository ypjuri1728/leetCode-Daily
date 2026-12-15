class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        make(0,nums,new ArrayList<>(),result);
        return result;
    }
 void make(int i , int[] nums,List<Integer> ans, List<List<Integer>> result) {
    if(i == nums.length){
        result.add(new ArrayList<>(ans));
        return;
    }
    ans.add(nums[i]);
    make(i+1, nums,ans,result); //pick
    //    backtack
        ans.remove(ans.size() - 1);

        // Not Pick
        make(i + 1, nums, ans, result);
    }
}

     
