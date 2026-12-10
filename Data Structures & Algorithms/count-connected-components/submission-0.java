class Solution {
    HashMap<Integer,List<Integer>> map;
    HashSet<Integer> set;
    public int countComponents(int n, int[][] edges) {
        map= new HashMap<>();
        set= new HashSet<>();
        for(int i=0;i<n;i++){
            map.put(i,new ArrayList<>());
        }
        for(int[] edge:edges){
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }
        int res=0;
        for(int i=0;i<n;i++){
            if(!set.contains(i)){
                dfs(i);
                res++;
            }
        }
        return res;
    }

    void dfs(int val){
        set.add(val);
        for(int i: map.get(val)){
            if(!set.contains(i)){
                dfs(i);
            }
        }
    }
}
