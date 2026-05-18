class Solution {
    public int maxArea(int[] heights) {
        int temp = 0;
        for(int i = 0; i< heights.length;i++){
            for(int j = i+1; j<heights.length;j++){
                int val = (j-i)*Math.min(heights[i],heights[j]);
                if(val>temp){
                    temp = val;
                }
            }
        }
        return temp;
    }
}
