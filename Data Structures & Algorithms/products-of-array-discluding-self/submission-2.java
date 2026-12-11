class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len =nums.length;
        int[] pre= new int[len];
        int[] suf= new int[len];

        pre[0]=1;
        suf[len-1]=1;
        for(int i=1;i<len;i++){
            pre[i]=nums[i-1]*pre[i-1];
            suf[len-i-1]=nums[len-i]*suf[len-i];
        }
        int[] res= new int[len];
        for(int i=0;i<len;i++){
            res[i]=pre[i]*suf[i];
        }
        return res;
    }
}  
