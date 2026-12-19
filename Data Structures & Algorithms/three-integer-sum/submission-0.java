class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int anchor = 0;
        List<List<Integer>> ans = new ArrayList<>();

        // sorting the array -- Arrays.sort() uses O(nlogn) complexity.
        Arrays.sort(nums);

        while (anchor < nums.length - 2){
            int left = anchor + 1;
            int right = nums.length - 1;

            if(anchor > 0 && nums[anchor] == nums[anchor - 1]){
                anchor++;
                continue;
            }

            while(left < right){
                int sum = nums[left] + nums[anchor] + nums[right];
                if(sum > 0){
                    right--;
                } else if (sum < 0){
                    left++;
                } else {
                    ans.add(List.of(nums[left], nums[anchor], nums[right]));
                    while(left < right && nums[left] == nums[left + 1]){
                        left++;
                    }
                    while(left < right && nums[right] == nums[right - 1]){
                        right--;
                    }
                    left++;
                    right--;
                }
            }

            anchor++;
        }
        return ans;
    }
}
