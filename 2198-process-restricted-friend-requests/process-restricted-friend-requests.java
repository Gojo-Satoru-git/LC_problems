class Solution {
    class DisjointSet{
        int[] parent ;
        int[] rank ;
        DisjointSet(int n){
            parent = new int[n];
            rank = new int[n];
            for(int i = 0 ; i < n ; ++i){
                parent[i] = i;
            }
        }
        int find(int u){
            if(u == parent[u])return u;
            return parent[u] = find(parent[u]);
        }
        void union(int u,int v){
            int px = find(u);
            int py = find(v);
            if(px == py)return;
            if(rank[px] > rank[py]){
                parent[py] = px;
            }else{
                parent[px] = py;
            }
            if(rank[px] == rank[py]) ++rank[py];

        }   
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DisjointSet ds = new DisjointSet(n);
        boolean[] ans  = new boolean[requests.length];
        Arrays.fill(ans,true);
        for(int i = 0 ; i < requests.length ; ++i){
            int[] r = requests[i];
            int pu = ds.find(r[0]);
            int pv = ds.find(r[1]);
            for(int[] res:restrictions){
                int pa = ds.find(res[0]);
                int pb = ds.find(res[1]);

                if((pa == pu && pb == pv) || (pa == pv && pb == pu)){
                    ans[i] = false;
                    break;
                }
                
            }
            if(ans[i])ds.union(r[0],r[1]);
        }
        return ans;
    }
}