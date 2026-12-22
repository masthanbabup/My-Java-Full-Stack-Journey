class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int l=nums.length;
        int[] res=new int[l];
        int c=0;
        int d=1;
        for(int i:nums){
                   if(i%2==0 ){
                        res[c]=i;
                        c+=2;
                    }
                    else {
                        res[d]=i;
                        d+=2;
                    }
            }
         
        return res;
    }
}