class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack <Integer> stack=new Stack<>();
        HashMap<Integer,Integer> table=new HashMap<>();
        int[] ans=new int[nums1.length];
        for(int i=0;i<nums2.length;i++){
            while(!stack.isEmpty() && nums2[i]>stack.peek()){
                int num=stack.pop();
                table.put(num,nums2[i]);
            }
            stack.push(nums2[i]);
        }

        for(int i=0;i<nums1.length;i++){
            
            ans[i]=table.getOrDefault(nums1[i],-1);
        }
        return ans;
    }
}