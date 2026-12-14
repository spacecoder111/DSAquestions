class Solution {
    public int totalHammingDistance(int[] nums) {
        int zero[]=new int[32];
        int one[]=new int[32];
        for(int i=0;i<nums.length;i++){
            int x=nums[i];
            for(int j=0;j<31;j++){
                if(((x>>j)&1)!=0) one[j]++;
                else zero[j]++;
            }
        }
        int ans=0;
        for(int i=0;i<31;i++){
            System.out.println(zero[i]+" "+ one[i]);
            ans+=(zero[i]*one[i]);
        }
        return ans;
    }
}