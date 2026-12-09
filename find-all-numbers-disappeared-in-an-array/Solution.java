class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        boolean[] visited=new boolean[nums.length+1];
        List<Integer> result=new ArrayList<>();
        for(int num:nums)
        {
            visited[num]=true;
        }
        for(int i=1;i<nums.length+1;i++)
        {
            if(!visited[i])
            {
                result.add(i);
            }
        }
        return result;
    }
}