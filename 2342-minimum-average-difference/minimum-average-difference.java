class Solution {
    public int minimumAverageDifference(int[] nums) {
        int f=0;
        int l=0;
        long leftSum=0;
        long rightSum=0;
        for(int i:nums){
            rightSum+=i;
            l++;
        }
        int i=0;
        long min=Integer.MAX_VALUE;
        int idx=0;
        while(l>0){
            leftSum+=nums[i];
            rightSum-=nums[i];
            l--;
            f++;
            
            long left_avg=leftSum/f;
            long right_avg= l==0?0:rightSum/l;
           long diff=Math.abs(left_avg-right_avg) ;
            if(diff<min){
                min=diff;
                idx=i;
            }
           //System.out.println(diff);
            i++;

        }
        return idx;

    }
}