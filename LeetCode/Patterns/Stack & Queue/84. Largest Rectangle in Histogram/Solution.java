class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack=new Stack<>();
        int width=0;
        int area=0;
        for(int i=0;i<heights.length;i++){
            while(!stack.isEmpty() && heights[i]<heights[stack.peek()]){
                int num=stack.pop();
                int rightlow=i;
                int leftlow=0;
                if(!stack.isEmpty()){
                    leftlow=stack.peek();
                }
                else{
                    leftlow=-1;
                }
                width=rightlow-leftlow-1;
                
                area=Math.max(area,width*heights[num]);

            }
            stack.push(i);
        }
        // agaar saare element increaseing order mai agaye toh sirf push hoga pop nhi toh same cheez vps krni padegi 
        
         while(!stack.isEmpty()){
                int num=stack.pop();
                int rightlow=heights.length;
                int leftlow=0;
                if(!stack.isEmpty()){
                    leftlow=stack.peek();
                }
                else{
                    leftlow=-1;
                }
                width=rightlow-leftlow-1;
                
                area=Math.max(area,width*heights[num]);

            }
        return area;
        
    }
}