class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums); //duplicate elements are next to each other for better comparison
        make(0, nums, new ArrayList<>(), result);
        return result;
    }
     void make(int index, int[] nums, List<Integer> current,List<List<Integer>> result) {
        result.add(new ArrayList<>(current));

        for(int i=index;i<nums.length;i++){
            if(i>index && nums[i] == nums[i-1]){
                //i+1 : out of bound cuz of i-1 to check(prev})
                continue;
            }
        
        current.add(nums[i]);
        make(i+1 , nums,current,result);//p
       
        current.remove(current.size() - 1); //backtarck
    }
}
}
        