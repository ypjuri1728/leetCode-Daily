class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits.isEmpty()) return result;
        String[] map = { "", "", "abc", "def", "ghi", "jkl", "mno","pqrs", "tuv","wxyz"}; 
        StringBuilder current = new StringBuilder();
        make(0,digits,current,result,map);
        return result;
    }
    void make(int index,String digits,StringBuilder current,List<String> result,String[] map){
        if(index == digits.length()){
            result.add(current.toString());
            return;
        }
        String s = map[digits.charAt(index)-'0'];
        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
        //pick 
        current.append(ch);
        //call
        make(index+1,digits,current,result,map);

        //bs
        current.deleteCharAt(current.length()-1);
        }
    }
}