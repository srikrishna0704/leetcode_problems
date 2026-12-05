class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int prefix=0;
        int n=nums.length;
        int count=0;
        map.put(0,1);
        for(int i=0;i<n;i++){
            prefix+=nums[i];
            int sum=prefix-k;
            if(map.containsKey(sum)){
                count+=map.get(sum);
            }
            map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
        return count;
    }
}