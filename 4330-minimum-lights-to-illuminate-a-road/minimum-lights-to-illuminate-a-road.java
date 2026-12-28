class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] illuminated = new boolean[n];
        int k = 0;
        for(int i = 0 ; i < n ; ++i){
            k = Math.max(k,lights[i] > 0 ? lights[i] + 1 : 0);
            illuminated[i] = k > 0;
            k = Math.max(--k,0);
        }
        k = 0;
        for(int i = n-1 ; i >= 0  ; --i){
            k = Math.max(k,lights[i] > 0 ? lights[i] + 1 : 0);
            illuminated[i] |= k > 0;
            k = Math.max(--k,0);
        }
        k = 0;
        int res = 0;
        //System.out.println(Arrays.toString(illuminated));
        for(int i = 0 ; i < n ; ++i){
            if(!illuminated[i]){
                ++k;
            }else{
                res += (int)Math.ceil((1.0*k)/3);
                k = 0;
            }
        }
        res += (int)Math.ceil((1.0*k)/3);
        return res;

    }
}