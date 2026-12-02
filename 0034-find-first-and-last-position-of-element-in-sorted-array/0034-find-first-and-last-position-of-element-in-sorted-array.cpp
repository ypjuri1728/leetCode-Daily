class Solution {
    private:
    int firstPosition(vector<int>& nums,int target){
        int n = nums.size();
        int first = -1;
        int left= 0, right = n-1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]==target){
                first = mid;
                right = mid-1;
            }else if(nums[mid]<target){
                left = mid+1;
            }else{
                right = mid-1;
            }
        }
        return first;
    }
    int secondPosition(vector<int>& nums, int target){
        int n = nums.size();
        int left = 0, right = n-1;
        int second = -1;
        while(left<=right){
            int mid = left+(right-left)/2;
            if(nums[mid]==target){
                second = mid;
                left = mid+1;
            }
            else if(nums[mid]<target){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
        }
        return second;
    }
public:
    vector<int> searchRange(vector<int>& nums, int target) {
       int First = firstPosition(nums,target);
       int second = secondPosition(nums,target);
        return {First,second};
    }
};