class Solution {
    public int trap(int[] height) {
        int len=height.length;
        int[] maxLeft= new int[len];
        int[] maxRight= new int[len];
        maxLeft[0]=0;
        maxRight[len-1]=0;
        for(int i=1;i<len;i++){
            maxLeft[i]=Math.max(height[i-1],maxLeft[i-1]);
            maxRight[len-i-1]=Math.max(height[len-i],maxRight[len-i]);
        }
        int res=0;
        for(int i=0;i<len;i++){
            if(Math.min(maxLeft[i],maxRight[i])>height[i]){
                res=res+(Math.min(maxLeft[i],maxRight[i])-height[i]);
            }
        }
        return res;
    }
}
