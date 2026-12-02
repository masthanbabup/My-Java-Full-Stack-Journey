class Solution {
    public boolean isPalindrome(String s) {
        String req="";
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                req+=s.charAt(i);
            }
        }
        String res=req.toUpperCase();
        int left=0;
        int right=res.length()-1;
        while(left<=right){
            if(res.charAt(left)==res.charAt(right)){
                left++;
                right--;
            }else{
                return false;
            }
        }return true;
    }
}