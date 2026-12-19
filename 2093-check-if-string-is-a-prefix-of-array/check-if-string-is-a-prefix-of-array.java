class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder ans = new StringBuilder();
        for(String str : words){
            ans.append(str);
            if(ans.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}