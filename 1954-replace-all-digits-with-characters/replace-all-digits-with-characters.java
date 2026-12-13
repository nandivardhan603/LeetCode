class Solution {
    public String replaceDigits(String s) {
        String ans="";
        for(int i=0;i<s.length();i++){
            if(i%2==0){
                ans=ans+(s.charAt(i)+"");
            }
            else{
                ans=ans+(shift(s.charAt(i-1),s.charAt(i)-'0')+"");
            }
        }
        return ans;
    }
    public char shift(char c,int x){
        char a=(char)(c+x);
        return a;
    }
}