class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        while(k>0){
            int[] tmp=nums.clone();        
        for(int i=0;i<n;i++){
                if(i>0 && nums[i]>nums[i-1]){
                    tmp[i]++;
                }if(i<n-1 && nums[i] <= nums[i + 1]){
                    tmp[i]--;
                }
        }
        k--;
        nums=tmp;
        }
        return nums;
    }
}