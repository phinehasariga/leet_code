class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // HashMap<Integer,Integer> map = new HashMap<>();
        // for(int bulb : bulbs){
        //     if(map.containsKey(bulb)){
        //         if(map.get(bulb) == 0){
        //             map.put(bulb,1);
        //         }else{
        //             map.put(bulb,0);
        //         }
        //     }else{
        //         map.put(bulb,1);
        //     }
        // }
        // List<Integer> res = new ArrayList<>();
        // for(int key : map.keySet()){
        //     if(map.get(key) == 1){
        //         res.add(key);
        //     }
        // }
        // if()
        // Collections.sort(res);
        // return res;
        boolean[] arr = new boolean[101];
        for(int b : bulbs){
            arr[b] = !arr[b];
        }
        List<Integer> res = new ArrayList<>();
        for(int i = 0;i <= 100;i++){
            if(arr[i]){
                res.add(i);
            }
        }
        return res;
    }
}