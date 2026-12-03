class Solution {
    public int maxArea(int[] heights) {
        int start=0;
        int end=heights.length-1;
        int max=0;
        int size=heights.length-1;
        while(end>start){
            int a=heights[start];
            int b=heights[end];
            size=end-start;
            int s=Math.min(a,b)*size;
            if(s>max){
                max=s;
            }
            if(a>b){
                end--;
            }else{
                start++;
            }
        }return max;
    }
}
