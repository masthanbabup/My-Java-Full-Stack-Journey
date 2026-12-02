class Solution {
    public void rotate(int[] nums, int k) {
        k%=nums.length;
        int[] res=new int[nums.length];
        int l=nums.length;
        int p1=0;
        int p2=0;
        for(int i=l-k;i<nums.length;i++){
            res[p1]=nums[i];
            p1++;

        }
        for(int i=0;i<l-k;i++){
            res[p1]=nums[i];
            p1++;
        }
        for(int i=0;i<nums.length;i++){
            nums[i]=res[i];
        }

    }
}