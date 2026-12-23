class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int  n=nums.length;
        int result_sum=0;
        int max_diff=Integer.MAX_VALUE;
        Arrays.sort(nums);
        for(int i=0 ; i<n-2;i++){
           int left=i+1;
           int right=n-1;
        while(left<right){
         int sum=nums[i]+nums[left]+nums[right];
         int diff=Math.abs(sum-target);
        if(diff<max_diff){
            max_diff=diff;
            result_sum=sum;
        }
            if(sum==target){
                return result_sum;
            }
            if(sum<target){
                left++;
            }
            else{
                right--;
            }
        }
        }
        return result_sum;
    }
}
        
        
        