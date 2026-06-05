Class Solution{
    public int FindMaxConsecutiveOnes( int nums[]){
        int count = 0
            max = 0
        for (int i=0 ; i<max.length; i++){
            if (nums[i] ==1){
                count+=1;
            }else {
                Math.max(max, count){
                count=0;
            }
        }
        }
        return Math.max(max,count);
       }
}