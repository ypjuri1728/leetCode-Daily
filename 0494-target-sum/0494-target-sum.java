class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return slove(nums,0,0,target);
    }
    static int slove(int[] nums,int index,int sum,int target){
        if(index == nums.length){
            if(sum == target){
                return 1;
            }
            return 0;
        }
        int add = slove(nums,index+1,sum+nums[index],target);
        int subtract = slove(nums,index+1,sum- nums[index],target);
        return add + subtract;
    }
}

