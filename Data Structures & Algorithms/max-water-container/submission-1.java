class Solution {
    public int maxArea(int[] heights) {

        int n = heights.length;

        int left = 0,right = n-1;

        int mw = 0;

        while(left<right)
        {
            int h = Math.min(heights[left],heights[right]);

            int w = right - left;

            int l = h*w;

            mw = Math.max(mw,l);

            if(heights[left]<heights[right])
            {
                left++;
            }

            else
            {
                right--;
            }
        }

        return mw;
        
    }
}
