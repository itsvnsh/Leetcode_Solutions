class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack=new Stack<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        int [] ans=new int[nums.length];

        for(int i=0;i<nums.length;i++){
            while(!stack.isEmpty() && nums[i]>stack.peek() ){
                int num=stack.pop();
                map.put(num,nums[i]);

            }
            stack.push(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            ans[i]=map.getOrDefault(nums[i],-1);
        }
        return ans;

    }
}