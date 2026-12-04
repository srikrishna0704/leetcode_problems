class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int n=nums.length;
        int prefix=0;
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for(int i=0;i<n;i++){
            prefix+=nums[i];
            prefix=((prefix%k)+k)%k;
            if(map.containsKey(prefix)){
                count+=map.get(prefix);
            }
            map.put((prefix),map.getOrDefault((prefix),0)+1);
        }
        return count;
    }
}