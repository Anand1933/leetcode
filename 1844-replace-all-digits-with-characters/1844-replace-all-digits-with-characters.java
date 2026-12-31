class Solution {
    public String replaceDigits(String s) {
        String ans="";

        for(int i=0; i<s.length(); i++){
            char ch= s.charAt(i);
            if(i%2!=0){
                int aspre=ch-'0';
                char prev=s.charAt(i-1);
                int aspast=(int) prev;

                int total=aspre+aspast;
                char c=(char) total;
                ans+=c;
                
            }
            else{
                ans+=ch;
            }
            

        }
        return ans;
    }
}