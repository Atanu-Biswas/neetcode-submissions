class Solution {
    public boolean validTree(int n, int[][] edges) {
        HashMap<Integer,List<Integer>> map = new HashMap<>();
        Queue<Integer> queue= new ArrayDeque<>();
        HashSet<Integer> set= new HashSet<>();

        for(int i=0;i<n;i++){
            map.put(i,new ArrayList<>());
        }

        for(int[] edge: edges){
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }

        queue.add(0);

        while(!queue.isEmpty()){
            int size =queue.size();
            for(int i=0;i<size;i++){
                int cur=queue.poll();
                List<Integer> ls= map.get(cur);
                int cnt=0;
                for(int num: ls){
                    if(set.contains(num)){
                        cnt++;
                        if(cnt==2){
                            return false;
                        }
                    }else{
                        queue.add(num);
                    }
                }
                set.add(cur);
                map.remove(cur);
            }
        }

        if(!map.isEmpty()){
            return false;
        }
        return true;

    }
}
