class Solution {
    public int maxArea(int[] heights) {
        
        int left =0;
        int right = heights.length-1;

        int mw= 0;
        while(left < right){
            int len = Math.min(heights[left],heights[right]);
            int wid = right - left;
            int cs = len * wid;

            if(cs > mw){
                mw = cs;
            }
            if(heights[left] < heights[right]){
                left++;
            }else{
                right--;
            }
        }

        return mw;
    }

}
