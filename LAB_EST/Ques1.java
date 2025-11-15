//416. Partition Equal Subset Sum


class Solution {
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i:nums){
            sum+=i;
        }
        if(sum%2==1)return false;
        
        
        int target=sum/2;
        boolean[] dp=new boolean[target+1];
        dp[0]=true;

        for(int num:nums){
            for(int i=target;i>=num;i--){
                if(dp[i-num])dp[i]=true;
            }
            if(dp[target])return true;
        }
        return dp[target];
    }
}
