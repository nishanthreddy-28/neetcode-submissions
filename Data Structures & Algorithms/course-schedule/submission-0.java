class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
         // cycle detection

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
            count++;
            for(int i:adj.get(node)){
                indegree[i]--;
                if(indegree[i]==0){
                    q.offer(i);
                }
            }
        }

        return count == numCourses ;

    }
}
