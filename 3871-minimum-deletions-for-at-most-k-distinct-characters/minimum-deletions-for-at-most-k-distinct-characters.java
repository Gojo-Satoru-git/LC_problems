class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int[] freq1 = new int[17];
        int dist = 0;
        for(char ch:s.toCharArray()){
            if(freq[ch - 'a'] == 0)++dist;
            freq[ch -  'a']++;
        }
        for(int f:freq){
            freq1[f]++;
        }
        int del = Math.max(0,dist - k);
        //System.out.println(dist+" "+del);
        int res = 0;
        for(int i = 0 ; i <= 16 && del > 0 ; ++i){
            if(freq1[i] > 0 && i != 0){
                int took = Math.min(del,freq1[i]);
                del -= took;
                res += (took * i);
                //System.out.println(i);
            }
        }
        //System.out.println(dist+" "+del);
        return res;


    }
}