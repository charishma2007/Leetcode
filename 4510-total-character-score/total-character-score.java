class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int sum=0;
        for(int i=0 ; i<chars.length() ; i++){
            int count=0;
            for(int j=0 ; j<word.length() ; j++){
                if(chars.charAt(i) == word.charAt(j)){
                    count++;
                }
            }
             sum += Math.min(count,limits[i]);
        }
        return sum;
    }
}