class Solution {
    public String replaceDigits(String s) {
        String ans = "";
        char[] l = s.toCharArray();
        for(int i=0;i<l.length;i++){
            if(i % 2 != 0){
                int num = Integer.parseInt(String.valueOf(l[i]));
                char d = (char)(l[i-1] + num);
                ans = ans + d;
            }
            if(i % 2 == 0){
                ans = ans + l[i];
            }
        }
        return ans;
    }
}