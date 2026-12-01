class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int len=nums.length;
        int left=0;
        int maxlen=0;
        if(len<2) return 0;
        for(int right=0;right<len;right++){
            while(nums[right]-nums[left]>1){
                left++;
            }
            if(nums[right]-nums[left]==1){
                maxlen=Math.max(maxlen,right-left+1);
            }
            
        }return maxlen;

        
        
        
    }
}