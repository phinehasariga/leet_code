class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res= new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        Set<Integer> keyset = map.keySet();
        for(int key : keyset){
            if(map.get(key) > nums.length/3){
                res.add(key);
            }
        }
        return res;
    }
}