class Solution {
    public int majorityElement(int[] nums) {
        int ele = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        Set<Integer> keys = map.keySet();
        for(int key : keys){
            if(map.get(key) > nums.length/2){
                ele = key;
            }
        }
        return ele;
    }
}