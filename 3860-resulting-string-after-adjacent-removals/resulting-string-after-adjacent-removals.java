class Solution {
    public String resultingString(String s) {
        int n = s.length();
        char[] stack = new char[n];
        int tos = -1;
        for(char ch:s.toCharArray()){
            if(tos == -1){
                stack[++tos] = ch;
            }else{
                int c1 = stack[tos] - 'a';
                int c2 = ch - 'a';
                int diff = Math.abs(c1-c2) % 24;
                if(diff == 1)tos--;
                else{
                    stack[++tos] = ch;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i <= tos ; ++i){
            sb.append(stack[i]);
        }
        return sb.toString();
    }
}