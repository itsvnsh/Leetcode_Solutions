class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack=new Stack<>();
        int [] ans=new int[nums.length];
        int n=nums.length;
        Arrays.fill(ans,-1);

        for(int i=0;i<2*n;i++){
            while(!stack.isEmpty() && nums[i%n]>nums[stack.peek()]){ // nums[i%n] this create circular array 
                int num=stack.pop();
                ans[num]=nums[i%n];
            }
            stack.push(i%n);
        }
        return ans;
    }
}