class Solution {
    public String kthDistinct(String[] arr, int k) {
        int no=0;
        
        for(int i=0; i<arr.length; i++){
            int count=0;
            for(int j=0; j<arr.length; j++){
                if(i==j){
                    continue;
                }
                else if(arr[i].equals(arr[j])){
                    count++;
                }
            }
            if(count==0){
                no++;
            }
            if(no==k){
                return arr[i];
            }
        }
        return "";
        
    }
}