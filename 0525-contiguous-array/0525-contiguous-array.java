class Solution {
    public int findMaxLength(int[] nums) {
        int max=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0)nums[i]=-1;
        }
        int prefix=0;
        int len=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<n;i++){
            prefix+=nums[i];
            if(map.containsKey(prefix)){
                len=i-map.get(prefix);
            }
            else{
                map.put(prefix,i);
            }
            max=Math.max(max,len);
        }
        return max;
    }
}