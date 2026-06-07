class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int ct = 0;
        int ct2 = 0;
        for(int i=0 ; i<nums.length ; i++){
           if(nums[i] == 1){
            ct++;
            ct2 = Math.max(ct , ct2);
           }else {
                ct = 0;
            }
        }
        return ct2;
    }
}


