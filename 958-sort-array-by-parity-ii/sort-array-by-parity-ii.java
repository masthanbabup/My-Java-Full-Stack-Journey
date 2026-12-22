class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int l=nums.length;
        int[] res=new int[l];
        int c=0;
        int d=1;
        for(int i=0;i<l;i++){
                   if(nums[i]%2==0 ){
                        res[c]=nums[i];
                        c+=2;
                    }
                    else {
                        res[d]=nums[i];
                        d+=2;
                    }
            }
         
        return res;
    }
}