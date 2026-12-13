class Solution {
    public int findDuplicate(int[] nums) {

        int n = nums.length;

        HashSet<Integer> set = new HashSet<>();

        int k = 0;

        for(int i=0;i<n;i++)
        {
            if(set.contains(nums[i]))
            {
                k = nums[i];

            }

            set.add(nums[i]);
        }

        return k;
        
    }
}
