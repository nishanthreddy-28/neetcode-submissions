class Solution {
    class Pair{
        int distance;
        int index;

        Pair(int distance,int index){
            this.distance=distance;
            this.index=index;
        }
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer>list=new ArrayList<>();

        PriorityQueue<Pair>pq=new PriorityQueue<>((a,b) ->{
            if(a.distance!=b.distance){
                return Integer.compare(b.distance,a.distance);
            }
            else{
                return Integer.compare(b.index,a.index);
            }
        });

        for(int i=0;i<arr.length;i++){
            int diff = Math.abs(arr[i]-x);
            pq.offer(new Pair(diff,i));

            if(pq.size()>k){
                pq.poll();
            }
        }

        while(!pq.isEmpty()){
            list.add(arr[pq.poll().index]);
        }


       Collections.sort(list); 
       return list;
    }
}