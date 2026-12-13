class Solution {
    public int maxAreaOfIsland(int[][] grid) {
 
         int maxarea = 0 ;

        boolean [][] visited = new boolean [grid.length][grid[0].length];

        for(int i =0 ; i< grid.length ;i++){
            for(int j=0; j<grid[0].length ; j++){
                if(!visited[i][j] && grid[i][j]==1){
                   int area = dfs(i,j,visited,grid);
                   maxarea = Math.max(area,maxarea);
                }
            }
        }

        return maxarea;
    }
    public int dfs(int i , int j , boolean [][]visited , int [][]grid){
        
        if(i<0 || j<0 || i>= grid.length || j>=grid[0].length || visited[i][j]||grid[i][j]==0)return 0;
        int area = 1;
        visited[i][j]=true;

        area+=dfs(i+1,j,visited,grid);
        area+=dfs(i-1,j,visited,grid);
        area+=dfs(i,j+1,visited,grid);
        area+=dfs(i,j-1,visited,grid);
        
        return area ;
    }
}
