class Solution {
    private int[] dfs(int i , int j , int[][] land , boolean[][] vis){
        int r1 = i , c1 = j , r2 = i, c2  =j;
        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
        ArrayDeque<int[]> stack = new ArrayDeque();
        stack.push(new int[]{i,j});
        while(!stack.isEmpty()){
            int[] cell = stack.pop();
            for(int[] dir:dirs){
                int dr = cell[0] + dir[0];
                int dc = cell[1] + dir[1];
                if(dr < 0 || dr >= land.length || dc < 0 || dc >= land[0].length || vis[dr][dc] || land[dr][dc] == 0)continue;
                vis[dr][dc] = true;
                r1 = Math.min(dr,r1);
                c1 = Math.min(dc,c1);
                r2 = Math.max(dr,r2);
                c2 = Math.max(dc,c2);
                stack.push(new int[]{dr,dc});
            }
        }
        return new int[]{r1,c1,r2,c2};
    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length , n = land[0].length;
        boolean vis[][] = new boolean[m][n];
        ArrayList<int[]> res = new ArrayList<>();
        for(int i = 0 ; i < m  ; ++i){
            for(int j = 0 ; j < n ; ++j){
                if(land[i][j] == 1 && !vis[i][j]){
                    vis[i][j] = true;
                    res.add(dfs(i,j,land,vis));
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}