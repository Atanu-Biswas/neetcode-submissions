class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]> stack= new Stack<>();
        int len= temperatures.length;
        int[] res= new int[len];
        for(int i=0;i<len;i++){
            int temp= temperatures[i];
            while(!stack.isEmpty() && temp>stack.peek()[0]){
                int[] cur= stack.pop();
                res[cur[1]]= i-cur[1];
            }
            stack.push(new int[]{temp,i});
        }
        return res;
    }
}
