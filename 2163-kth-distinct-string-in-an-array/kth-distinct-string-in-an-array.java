class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String s : arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        int nk = 1;
        for(String s : arr){
            if(nk == k && map.get(s) == 1){
                return s;
            }
            if(map.get(s) == 1){
                nk++;
            }
        }
        return "";
    }
}