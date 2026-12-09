class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        int len=nums.length;
        int var=(len/2);
        float[] res=new float[var];
        int c1=0;
        int c=0;
        int left=0;
        int right=len-1;
        while(c<(len/2) && left <right){
            int temp1=nums[left]+nums[right];
            res[c1]=(float) temp1/2;
            c1++;
            c++;
            left++;
            right--;


        }
        int temp=0;
        for(int  i=0;i<var;i++){
            if(res[i]<res[temp]){
                temp=i;
            }

        }
        return res[temp];
        
        
    }
}