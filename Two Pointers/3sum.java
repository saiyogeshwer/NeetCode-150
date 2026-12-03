class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> op=new ArrayList<>();
        for(int i=0;i<nums.length-1;i++){
            for(int j=0;j<nums.length-i-1;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        for(int i=0;i<nums.length-2;i++){
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
            int a=nums[i];
            int b=nums[j];
            int c=nums[k];
            if(a+b+c==0){
                if(!op.contains(Arrays.asList(a,b,c))){
                                op.add(Arrays.asList(a,b,c));
                }

                j++;
                k--;
            }
            else if(a+b+c<0){
                j++;
            }else {
                k--;
            }
            }
        }
        return op;
    }
}
