class Solution {
    public int largestRectangleArea(int[] heights) {

        int max = 0, n = heights.length;
        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<n; i++){
            while(!stack.isEmpty() && heights[stack.peek()] > heights[i]){
                int h = heights[stack.pop()];
                int right = i;
                int left = (stack.isEmpty())?-1:stack.peek();
                int width = right - left - 1;
                max = Math.max(max, h * width);
            }
            stack.push(i); 
        }
            

        while (!stack.isEmpty()) {
            int h = heights[stack.pop()];
            int right = n;  
            int left = (stack.isEmpty())?-1:stack.peek();
            int width = right - left - 1;
            max = Math.max(max, h * width);
        }
        return max;
    }
}
