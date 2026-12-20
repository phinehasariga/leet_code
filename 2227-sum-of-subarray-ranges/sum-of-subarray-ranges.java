class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        long largest = 0;
        long smallest = 0;
        for(int i=0;i<nums.length;i++){
            largest = nums[i];
            smallest = nums[i];
            for(int j=i;j<nums.length;j++){
                if(nums[j] > largest){
                    largest = nums[j];
                }
                if(nums[j] < smallest){
                    smallest = nums[j];
                }
                sum += largest - smallest;
            }
        }
        return sum;
    }
}