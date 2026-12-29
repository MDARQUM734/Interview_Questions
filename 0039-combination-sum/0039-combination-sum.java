class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        int n = candidates.length;
        helper(candidates,target,0,result,0,new ArrayList<>());
        return result;
    }
    public void helper(int[] candidates, int target,int idx,List<List<Integer>> result,int sum,List<Integer> list){
        if(idx >= candidates.length || sum > target) return;
        if(sum == target){
            result.add(new ArrayList<>(list));
            return;
        }
        list.add(candidates[idx]);
        helper(candidates,target,idx,result,sum+candidates[idx],list);
        list.remove(list.size()-1);
        helper(candidates,target,idx+1,result,sum,list);
    }
}