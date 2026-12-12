class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long first=0;
        long second=0;

        for(int num:nums){
            long val=(long)Math.abs(num);
            if(val>=first){
                second=first;
                first=val;

            }else if(val>second){
                second=val;
            }
        }
        return first*second*100000;
    }
}