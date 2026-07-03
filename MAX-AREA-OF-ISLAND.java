class Solution {
    int[]dx={-1,1,0,0};
    int[]dy={0,0,-1,1};
    public int dfs(int x,int y,int[][] visit,int[][]grid){
        visit[x][y]=1;
        int count=1;
        for(int i=0;i<4;i++){
            int nx=x+dx[i];
            int ny=y+dy[i];

            if(nx>=0 && ny>=0 && nx<grid.length && ny<grid[0].length && visit[nx][ny]!=1 && grid[nx][ny]==1)
                count+=dfs(nx,ny,visit,grid);
            }
        return count;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int max=0;
        int[][]visit=new int[grid.length][grid[0].length];

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(visit[i][j]!=1&&grid[i][j]==1){
                   int curr= dfs(i,j,visit,grid);
                   max=Math.max(max,curr);
                }
            }
        }
        return max;
    }
}