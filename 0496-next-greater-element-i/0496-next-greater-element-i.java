class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer,Integer> map=new HashMap<>();
        Stack<Integer> q=new Stack<>();
        int n1=nums1.length;
        int n2=nums2.length;
        for(int i=n2-1;i>=0;i--){
            while(!q.isEmpty() && q.peek()<=nums2[i]){
                q.pop();
            }
            if(q.isEmpty()){
                map.put(nums2[i],-1);
            }
            else{
                map.put(nums2[i],q.peek());
            }
            q.push(nums2[i]);
        }
        for(int i=0;i<n1;i++){
            nums1[i]=map.get(nums1[i]);
        }
        return nums1;
    }
}