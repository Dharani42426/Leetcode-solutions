class Solution {
    public int[] getAverages(int[] nums, int k) {
        int len = nums.length;
        int[] ans = new int[len];
        Arrays.fill(ans,-1);
        if(k==0){
            return nums;
        }
        int left = 0;
        int size = 2*k + 1;
        long sum = 0;
        if(len<size){
            return ans;
        }
        for(int i=0; i<size; i++){
            sum += nums[i];
        }
        ans[k] = (int)(sum/size);
        for(int right = size;right<nums.length; right++){
            sum = sum-nums[left] + nums[right];
            left++;
            int center = right-k;
            ans[center] = (int)(sum/size);
        }
        return ans;
}
}