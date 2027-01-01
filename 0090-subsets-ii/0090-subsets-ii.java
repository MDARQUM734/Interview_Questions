class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        // HashSet<List<Integer>> set = new HashSet<>();
        helper(nums,result,new ArrayList<>(),0);
        // for(List<Integer> l : set){
        //     result.add(l);
        // }
        return result;
    }
    public void helper(int[] nums,List<List<Integer>> result,List<Integer> list,int idx){
        result.add(new ArrayList<>(list));
        for(int i=idx; i<nums.length; i++){
            if(i > idx && nums[i] == nums[i-1]) continue;
            list.add(nums[i]);
            helper(nums,result,list,i+1);
            list.remove(list.size()-1);
        }
    }
}