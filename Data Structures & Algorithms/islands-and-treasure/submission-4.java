class Solution {
    class Pair{
        int i;
        int j;
        Pair(int i,int j){
            this.i=i;
            this.j=j;
        }
    }
    public void islandsAndTreasure(int[][] grid) {
        Queue<Pair>q= new LinkedList<>();
        boolean [][]visited = new boolean [grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                q.offer(new Pair(i,j));
                visited[i][j]=true;
                }
            }
        }

        while(!q.isEmpty()){
            int size=q.size();
            for(int i=0;i<size;i++){
                Pair node = q.poll();
                int row = node.i ;
                int col = node.j;

                int []dr ={-1,1,0,0};
                int []dc ={0,0,-1,1};

                for(int k=0;k<4;k++){
                    int nr = row+ dr[k];
                    int nc = col + dc[k] ;

                    if(nr<0 || nc<0 || nr>=grid.length || nc>=grid[0].length||visited[nr][nc])continue;

                    if(grid[row][col]+1<=grid[nr][nc]){
                        grid[nr][nc]=1+grid[row][col];
                        q.offer(new Pair(nr,nc));
                        visited[nr][nc]=true;
                    }
                }
            }
        }
    }
}
