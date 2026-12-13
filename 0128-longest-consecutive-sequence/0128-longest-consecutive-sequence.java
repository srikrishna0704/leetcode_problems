class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int n=nums.length;
        int max=0;
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        for(int num: set){
            if(!set.contains(num-1)){
                int curNum=num;
                int count=1;
            while(set.contains(curNum+1)){
                count++;
                curNum++;
            }
            max=Math.max(max,count);
            }
        }
        return max;
    }
}