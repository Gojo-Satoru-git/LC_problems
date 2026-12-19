class Solution {
    public boolean isPrefixString(String str, String[] words) {
        int idx = 0;
        for(String s:words){
            int len = s.length();
            if(idx + len > str.length())break;
            //System.out.println(str.substring(idx,idx+len));
            if(!str.substring(idx,idx+len).equals(s))return false;
            idx = idx + len;
        }
        //System.out.println(idx);
        if(idx != str.length())return false;
        return true;
    }
}