class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left=0;
        int right=numbers.length-1;
        //for(int i=0;i<numbers.length/2+1;i++){
        while(left<right){
            if(target==numbers[left]+numbers[right]){
                return new int[]{left+1,right+1};
            }
            else if(target<numbers[left]+numbers[right]){
                right=right-1;
            }
            else{
                left=left+1;
            }
        }
        return null;
    }
}
