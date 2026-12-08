class Solution {
    
    HashMap<Integer,List<Integer>> map;
    HashSet<Integer> visited;
    int[] res;
    int index;

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        map= new HashMap<>();
        visited= new HashSet<>();
        res= new int[numCourses];
        index=0;

        for(int i=0;i<numCourses;i++){
            map.put(i,new ArrayList<>());
        }
        for(int[] pre: prerequisites){
            map.get(pre[0]).add(pre[1]);
        }
        for(int i=0;i<numCourses;i++){
            if(!dfs(i)){
                return new int[]{};
            }
        }
        return res;
    }

    boolean dfs(int cur){

        if(!map.containsKey(cur)){
            return true;
        }

        if(map.get(cur).isEmpty()){
             res[index]=cur;
             index++;
             map.remove(cur);
             return true;
        }

        if(visited.contains(cur)){
            return false;
        }
        visited.add(cur);
        for(int idx: map.get(cur)){
            if(!dfs(idx)) return false;
        }

        res[index]=cur;
        index++;

        visited.remove(cur);
        map.remove(cur);
        return true;
    }
}
