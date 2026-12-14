class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Double> stack= new  Stack<>();
        int[][] matrix= new int[position.length][2];
        for(int i=0;i<position.length;i++){
            matrix[i][0]=position[i];
            matrix[i][1]=speed[i];
        }
        Arrays.sort(matrix,(a,b)->b[0]-a[0]);
        for(int i=0;i<matrix.length;i++){
            double timeToReach= (double)(target-matrix[i][0])/matrix[i][1];
            if(stack.isEmpty()){
                stack.push(timeToReach);
            }else{
                 if(stack.peek()<timeToReach) stack.push(timeToReach);
            }
            
        }
        return stack.size();
    }
}
