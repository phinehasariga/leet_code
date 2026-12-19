class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // StringBuilder ans = new StringBuilder();
        // for(String str : words){
        //     ans.append(str);
        //     if(ans.toString().equals(s)){
        //         return true;
        //     }
        // }
        // return false;
        int idx = 0;
        for(String word : words){
            if(!s.startsWith(word , idx)){
                return false;
            }
            idx += word.length();
            if(idx == s.length()){
                return true;
            }
        }
        return false;
    }
}