class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int max = nums[0];
        int min = nums[0];
        for(int i=0; i<nums.length; i++){
            if(nums[i]>max){
                max = nums[i];
            }
            if(nums[i]<min){
                min = nums[i];
            }
        }
        List<Integer> result = new ArrayList<>();
        for(int i=min; i<=max; i++){
          boolean found = false;
          for(int j=0; j<nums.length; j++){
            if(nums[j]==i){
                found = true;
                break;
            }
          }
          if(!found){
            result.add(i);
          }
        }
        return result;
    }
}