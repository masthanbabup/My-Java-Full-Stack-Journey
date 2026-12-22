class Solution {
    public String firstPalindrome(String[] words) {
        
        String s="";
        for(int i=0;i<words.length;i++){
                s=words[i];
                int l=words[i].length();
                int left=0;
                int right=l-1;
                while(left<=right){
                     if(s.charAt(left)!=s.charAt(right)){
                        break;
                    }
                    left++;
                    right--;
                }
                if(left>right){
                    return s;
                }
               

        }return "";
    }
}