class Solution {
    public int numRescueBoats(int[] people, int limit) {
        boolean swap=false;
        do{
            swap=false;
        for(int i=0;i<people.length-1;i++){
            if(people[i]>people[i+1]){
                int temp=people[i];
                people[i]=people[i+1];
                people[i+1]=temp;
                swap=true;
            }
            
        }
        }while(swap);
        int count=0;
        int start=0;
        int end=people.length-1;
        while(start<=end){
            if(people[start]+people[end]<=limit){
                count++;
                start++;
                end--;
            }else{
                end--;
                count++;
            }
        }
        return count;
    }
}
