class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int result=Integer.MAX_VALUE;
        int start=0;
        int end=-1;
        int sum=0;
        while (end<nums.length-1){
            if (end!=-1 && nums[end]>=target) return 1;
            if (sum>=target){
                while (start<end && sum>=target){
                    sum-=nums[start++];
                }
                result=Math.min(result,end-start+2);
            }
            sum+=nums[++end];
        }
        if (nums[end]>=target) return 1;
        if (sum>=target){
            while (start<end && sum>=target){
                sum-=nums[start++];
            }
            result=Math.min(result,end-start+2);
        }
        if (start==0 && end==nums.length-1 && sum<target){
            return 0;
        }else{
            return result;
        }
    }
}
