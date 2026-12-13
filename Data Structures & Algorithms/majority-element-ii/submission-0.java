class Solution {
    public List<Integer> majorityElement(int[] nums) {

        int n = nums.length;

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }

        

        List<Integer> a = new ArrayList<>();
        
        for(int k : map.keySet())
        {
            if(map.get(k)>n/3)
            {
                a.add(k);
            }
        }
        return a;

    }
}