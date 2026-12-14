class Solution {
    class Pair{
        int i ;
        int j ;
        Pair(int i ,int j){
            this.i =i;
            this.j =j;
        }
    }
    public void solve(char[][] board) {
        boolean [][]visited = new boolean [board.length][board[0].length];
        Queue<Pair>q = new LinkedList<>();
        for(int i=0 ;i<board.length ; i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]=='O' && (i==0 || j==0 || i==board.length-1 || j==board[0].length-1)){
                      visited[i][j]=true;
                      q.offer(new Pair(i,j));
                }
            }
        }

        while(!q.isEmpty()){
            int size = q.size();

            for(int i=0;i<size;i++){
                Pair node = q.poll();
                int row = node.i ;
                int col = node.j;

                int []dr ={-1,1,0,0};
                int []dc ={0,0,-1,1};

                for(int k=0;k<4;k++){
                    int nr = row+ dr[k];
                    int nc = col + dc[k] ;

                    if(nr<0 || nc<0 || nr>=board.length || nc>=board[0].length || board[nr][nc]=='X' || visited[nr][nc] )continue;

                    if(board[nr][nc]=='O' && !visited[nr][nc]){
                       q.offer(new Pair(nr,nc));
                       visited[nr][nc]=true;
                    }
                }
            }
        }

        for(int i=0;i<board.length;i++){
          for(int j=0;j<board[0].length;j++){
              if(!visited[i][j] && board[i][j]=='O'){
                board[i][j]='X';
              }
          }
        }

        
    }
}
