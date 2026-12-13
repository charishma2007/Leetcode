class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);
        for(int i=1 ; i<n ; i+=2){
            char prev = s.charAt(i-1);
            int curr = s.charAt(i)-'0';
            char shifted = (char)(prev+curr);
            sb.setCharAt(i,shifted);

           
            
        }
        return sb.toString();


    }
}