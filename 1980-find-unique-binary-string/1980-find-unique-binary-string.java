class Solution {
    String ans ="";
    public String findDifferentBinaryString(String[] nums) {
        HashSet<String> set = new HashSet<>();
        for(String str :nums){
            set.add(str);
        }
        slove("",nums.length,set);
        return ans;
        
    }
    void slove(String s,int n,HashSet<String> set){
        if(!ans.isEmpty()) return;
        if(s.length()== n){
            if(!set.contains(s)){
                ans = s;
            }
            return;
        }
        slove(s+"0",n,set);
        slove(s+"1",n,set);
    }
}