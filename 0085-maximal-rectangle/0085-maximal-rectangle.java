class Solution {
    public int maximalRectangle(char[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int[] arr = new int[col];
        int maxArea = 0;

        for(int i=0 ; i<row ; i++){
            for(int j=0 ; j<col ; j++){
                if(matrix[i][j] == '1'){
                    arr[j]++;
                }
                else{
                    arr[j] = 0;
                }
            }

            int area = getMaxArea(arr);

            if(area > maxArea){
                maxArea = area;
            }
        }

        return maxArea;
    }

    public int getMaxArea(int[] arr) {
        int n = arr.length;
        int maxArea = 0;
        int[] nSE = nextSmallest(arr);
        int[] pSE = prevSmallest(arr);
        
        for(int i=0 ; i<n ; i++){

            int width = nSE[i] - pSE[i] - 1;
            int height = arr[i];
            int area = height * width;

            if(maxArea < area){
                maxArea = area;
            }
        }

        return maxArea;
    }

    public int[] nextSmallest(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i=n-1 ; i>=0 ; i--){
            while(!stack.isEmpty() && (arr[stack.peek()] >= arr[i])){
                stack.pop();
            }

            if(stack.isEmpty()){
                result[i] = n;
            }
            else{
                result[i] = stack.peek();
            }
            stack.push(i);
        }

        return result;
    }
    
    public int[] prevSmallest(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i=0 ; i<n ; i++){
            while(!stack.isEmpty() && (arr[stack.peek()] >= arr[i])){
                stack.pop();
            }

            if(stack.isEmpty()){
                result[i] = -1;
            }
            else{
                result[i] = stack.peek();
            }
            stack.push(i);
        }

        return result;
    }
}