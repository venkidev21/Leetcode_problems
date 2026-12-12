class Solution {
    public long maxProduct(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        long pro=(long)nums[nums.length-1]* nums[nums.length-2];
        // long prot=(long)nums[nums.length-1]* nums[nums.length-2]*nums[nums.length-3];
        // long rpro=(long)pro*;
        // return prot>rpro?prot:rpro;
        return pro*100000L;
    }
}