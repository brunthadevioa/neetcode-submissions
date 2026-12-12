class Solution {
    public int trap(int[] height) {

        int n = height.length;

        int left = 0, right = n-1;

        int lm = 0,rm = 0;

        int tw = 0;

        while(left<right)
        {
            if(height[left]<=height[right])
            {
                if(height[left]>=lm)
                {
                    lm = height[left];
                }

                else
                {
                    tw += lm - height[left];
                }

                left++;
            }

            else
            {
                if(height[right]>=rm)
                {
                    rm = height[right];
                }

                else
                {
                    tw += rm - height[right];
                }

                right--;
            }
        }

        return tw;

        
        
    }
}
