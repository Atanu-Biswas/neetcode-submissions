class Solution {

    HashSet<Integer> visited;
    HashMap<Integer,List<Integer>> map;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
    
      visited= new HashSet<>();
      map= new HashMap<>();

      for(int i=0;i<numCourses;i++){
        map.put(i, new ArrayList<>());
      }
      for(int[] pre: prerequisites){
        map.get(pre[0]).add(pre[1]);
      }
      for(int i=0;i<numCourses;i++){
        if(!dfs(i)) return false;
      }
    return true;
    }

    boolean dfs(int index){

        if(map.get(index).isEmpty()) return true;
        if(visited.contains(index)) return false;
        visited.add(index);

        for(int idx :map.get(index)){
            if(!dfs(idx)) return false;
        }
        map.get(index).clear();
        visited.remove(index);

        return true;
    }
}
