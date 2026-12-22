class Solution {
    public boolean checkIfExist(int[] arr) {

        for(int i=0;i<arr.length;i++){
            int req=arr[i]*2;
            for(int j=0;j<arr.length;j++){
                if(req==arr[j] && i!=j){
                    return true;
                }
            }
        }return false;
    }
}