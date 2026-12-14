class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int []ans = new int [numCourses];
        int []indegree = new int [numCourses];
      
         List<List<Integer>>adj = new ArrayList<>(); 
        for(int i=0;i<numCourses;i++){
           adj.add(new ArrayList<>());
        } 

        for(int []pre : prerequisites ){
            int u =pre[0];
            int v =pre[1];

            adj.get(v).add(u);
            indegree[u]++;
        }

        Queue<Integer>q = new LinkedList<>();

        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        
        int count = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            ans[count]=node;
            count++;
            for(int i:adj.get(node)){
                indegree[i]--;
                if(indegree[i]==0){
                    q.offer(i);
                }
            }
        }

        if(count != numCourses)return new int []{} ;

        
        return ans ;
    }
}
