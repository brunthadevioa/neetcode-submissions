class Solution {
    public int maxArea(int[] h) {

        int n = h.length;

        int l = 0,r = n-1;

        int mw = 0;

        while(l<r)
        {
            int h1 = Math.min(h[l],h[r]);

            int w = r - l;

            int wa = h1*w;

            mw = Math.max(mw,wa);

            if(h[l]<h[r])
            {
                l++;
            }

            else
            {
                r--;
            }
        }

        return mw;
        
    }
}
