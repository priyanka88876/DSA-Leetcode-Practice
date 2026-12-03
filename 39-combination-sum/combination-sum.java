class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {

      List<List<Integer>> ans = new ArrayList<>();
        back(candidates, target, 0, 0, new ArrayList<>(), ans);
        return ans;
    }

    void back(int[] arr, int target, int i, int total, List<Integer> temp, List<List<Integer>> ans)
    {
        if(total == target)
        {
            ans.add(new ArrayList<>(temp));
            return; 
            }
        if(total > target || i >= arr.length)
        {
            return;
        }

        temp.add(arr[i]);
        back(arr, target, i, total+arr[i], temp, ans);
        temp.removeLast();
        back(arr, target, i+1, total, temp, ans); 
    }
}