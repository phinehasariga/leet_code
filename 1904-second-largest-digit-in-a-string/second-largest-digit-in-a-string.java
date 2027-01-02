class Solution {
    public int secondHighest(String s) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int num = c - '0';
                if(num > largest){
                    second = largest;
                    largest = num;
                }if(num < largest && num > second){
                    second = num;
                }
            }
        }
        if(second == largest || second < 0){
            return -1;
        }
        return second;
    }
}