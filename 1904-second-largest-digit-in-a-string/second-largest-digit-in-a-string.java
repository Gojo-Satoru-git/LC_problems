class Solution {
    public int secondHighest(String s) {
       int max1 = -1;
       int max2 = -1;
       for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int n = ch - '0';
                if(n > max1){
                    max2 = max1;
                    max1 = n;
                }else if(max1 != n && n > max2){
                    max2 = n;
                }
            }
       }
       return max2; 
    }
}