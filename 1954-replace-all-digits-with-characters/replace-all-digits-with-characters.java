class Solution {
    public String replaceDigits(String s) {
        // String ans = "";
        // char[] l = s.toCharArray();
        // for(int i=0;i<l.length;i++){
        //     if(i % 2 != 0){
        //         int num = Integer.parseInt(String.valueOf(l[i]));
        //         char d = (char)(l[i-1] + num);
        //         ans = ans + d;
        //     }
        //     if(i % 2 == 0){
        //         ans = ans + l[i];
        //     }
        // }
        // return ans;

        char arr[] = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 != 0) {
                arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
            }
        }
        return new String(arr);
    }
}