class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        Set<Integer> hs=new HashSet<>();
        for(int i:nums){
            hs.add(i);
        }
        for(int j:nums){
            int rev=0;
            int tmp=j;
            while(tmp>0){
                rev =rev*10 + tmp%10;
                tmp/=10;
            }
            if(!hs.contains(rev)){
                return j;
            }
        }
        return -1;
    }
}