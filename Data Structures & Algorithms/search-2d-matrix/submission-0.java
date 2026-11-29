class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        for(int r = 0; r<matrix.length ; r++){

            int[] nums = matrix[r];
            if(nums[nums.length-1] >= target){
                int l = 0;
                int h = nums.length-1;

                while(l<=h){
                    int m = (l+h)/2;

                    if(nums[m] == target){
                        return true;
                    }else if(nums[m] < target){
                        l = m + 1; 
                    }else{
                        h = m - 1;
                    }
                }
            }
        }

        return false;
    }
}
