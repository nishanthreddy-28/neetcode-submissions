class Solution {
    class Pair{
        int i;
        int j;
        Pair(int i,int j){
            this.i=i;
            this.j=j;
        }
    }
    public int orangesRotting(int[][] grid) {
        Queue<Pair>q = new LinkedList<>();

        int fresh = 0;
    

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    fresh++;
                }
                if(grid[i][j]==2){

                    q.offer(new Pair(i,j));
                }
            }
        }

        int time=-1;
        if(fresh==0)return 0;

        while(!q.isEmpty() ){
            int size= q.size();
            for(int i=0;i<size;i++){
                Pair node = q.poll();
                int row = node.i ;
                int col = node.j;

                int []dr ={-1,1,0,0};
                int []dc ={0,0,-1,1};

                for(int k=0;k<4;k++){
                    int nr = row+ dr[k];
                    int nc = col + dc[k] ;

                    if(nr<0 || nc<0 || nr>=grid.length || nc>=grid[0].length || grid[nr][nc]==0 )continue;

                    if(grid[nr][nc]==1){
                        fresh--;
                        grid[nr][nc]=2;
                        q.offer(new Pair(nr,nc));

                    }
                }
            }
            time++;
        }
       if(fresh!=0)return -1;
       return time;
    }
}
