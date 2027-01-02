class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int ans=-1;
        for(int i=0; i<s.length(); i++){
            int num=s.charAt(i)-'0';
            if(num>=0 && num<=9){
                // int num = ch-'0';
                if(num>largest){
                    ans=largest;
                    largest=num;
                    
                }
                if(num<largest && num>ans){
                    ans=num;
                }

            }
        }
        return ans;
        
    }
}