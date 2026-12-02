class Solution {
    public void rotate(int[] nums, int k) {
        int l=nums.length;
        k%=l;
        int[] res=new int[l];
        int p1=0;
        for(int i=l-k;i<l;i++){
            res[p1]=nums[i];
            p1++;

        }
        for(int i=0;i<l-k;i++){
            res[p1]=nums[i];
            p1++;
        }
        for(int i=0;i<l;i++){
            nums[i]=res[i];
        }

    }
}