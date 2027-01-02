class Solution {
    public int secondHighest(String s) {
        int c=0;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                c++;
            }
        }
        int[] arr=new int[c];
        c=0;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                arr[c]=s.charAt(i)-'0';
                c++;
            }
        }
        if(c<2){
            return -1;
        }
        int temp=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>arr[temp]){
                temp=i;
            }
        }
        int temp2 = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < arr[temp]) {
                if (temp2 == -1 || arr[i] > arr[temp2]) {
                    temp2 = i;
                }
            }
        }
        if(temp2==-1){
            return -1;
        }
        return arr[temp2];
        

    }
}